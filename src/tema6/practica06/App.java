package tema6.practica06;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import tema6.practica03.Validador;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Práctica 6 (final): gestión de un instituto. */
public class App {
    private static final String JSON = """
            [{"dni":"12345678Z", "nombre":"Ana", "edad":19, "notas":[8.5, 9.0, 7.5]},
             {"dni":"87654321X", "nombre":"Pepe", "edad":20, "notas":[4.0, 3.5, 5.0]},
             {"dni":"1234A",     "nombre":"Teo", "edad":18, "notas":[6.0, 7.0]},
             {"dni":"11223344B", "nombre":"Juan", "edad":22, "notas":[5.0, 6.5, 6.0]},
             {"dni":"44332211C", "nombre":"Ada", "edad":19, "notas":[10.0, 9.5, 9.0]}]
            """;

    /** Lee los alumnos del JSON. */
    public static List<Alumno> leerJson(String json) {
        Type tipo = new TypeToken<List<Alumno>>() {}.getType();
        return new Gson().fromJson(json, tipo);
    }

    /** Crea un documento XML con el nombre, el dni y la media de cada alumno. */
    public static Document crearXml(List<Alumno> alumnos) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        Element raiz = doc.createElement("aprobados");
        doc.appendChild(raiz);
        for (Alumno a : alumnos) {
            Element alumno = doc.createElement("alumno");
            alumno.setAttribute("dni", a.getDni());
            Element nombre = doc.createElement("nombre");
            nombre.setTextContent(a.getNombre());
            alumno.appendChild(nombre);
            Element media = doc.createElement("media");
            // redondeo a dos decimales con punto, para que otro programa pueda leer el número
            media.setTextContent(String.valueOf(Math.round(a.getMedia() * 100) / 100.0));
            alumno.appendChild(media);
            raiz.appendChild(alumno);
        }
        return doc;
    }

    /** Convierte el documento en texto tabulado. */
    public static String aTexto(Document doc) throws Exception {
        Transformer t = TransformerFactory.newInstance().newTransformer();
        t.setOutputProperty(OutputKeys.INDENT, "yes");
        StringWriter salida = new StringWriter();
        t.transform(new DOMSource(doc), new StreamResult(salida));
        return salida.toString();
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 2. Leer el JSON y descartar DNI incorrectos ===");
        List<Alumno> leidos = leerJson(JSON);
        List<Alumno> validos = leidos.stream()
                .filter(a -> Validador.esDni(a.getDni()))
                .collect(Collectors.toList());
        System.out.println("Leídos: " + leidos.size() + ". Válidos: " + validos.size());

        System.out.println("\n=== 3. Buscar por DNI ===");
        Map<String, Alumno> instituto = new HashMap<>();
        for (Alumno a : validos) instituto.put(a.getDni(), a);
        for (String dni : new String[]{"11223344B", "00000000T"}) {
            Alumno a = instituto.get(dni);
            System.out.println(dni + " -> " + (a == null ? "no existe" : a.getNombre()));
        }

        System.out.println("\n=== 4. Medias y aprobados ===");
        instituto.values().stream().forEach(a -> System.out.println(a));
        List<Alumno> aprobados = instituto.values().stream()
                .filter(a -> a.getMedia() >= 5)
                .sorted((a1, a2) -> Double.compare(a2.getMedia(), a1.getMedia()))   // de mayor a menor
                .collect(Collectors.toList());
        System.out.println("Aprobados: " + aprobados.stream()
                .map(a -> a.getNombre())
                .collect(Collectors.joining(", ")));

        System.out.println("\n=== 5. XML con los aprobados ===");
        System.out.println(aTexto(crearXml(aprobados)));
    }
}
