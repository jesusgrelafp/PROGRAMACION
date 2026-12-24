package tema6.practica05;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/** Práctica 5: agenda de contactos en JSON (Gson) y XML (DOM). */
public class App {

    /** Texto de la primera etiqueta con ese nombre dentro del elemento. */
    private static String texto(Element e, String etiqueta) {
        return e.getElementsByTagName(etiqueta).item(0).getTextContent();
    }

    /** Crea la lista de contactos a partir del documento XML. */
    public static List<Contacto> leerContactos(Document doc) {
        List<Contacto> contactos = new ArrayList<>();
        NodeList nodos = doc.getElementsByTagName("contacto");
        for (int i = 0; i < nodos.getLength(); i++) {
            Element e = (Element) nodos.item(i);
            contactos.add(new Contacto(texto(e, "nombre"), texto(e, "telefono"), texto(e, "correo")));
        }
        return contactos;
    }

    /** Convierte el documento en texto. */
    public static String aTexto(Document doc) throws Exception {
        Transformer t = TransformerFactory.newInstance().newTransformer();
        StringWriter salida = new StringWriter();
        t.transform(new DOMSource(doc), new StreamResult(salida));
        return salida.toString();
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== 1. De lista a JSON ===");
        List<Contacto> agenda = new ArrayList<>();
        agenda.add(new Contacto("Ana", "612345678", "ana@fp.es"));
        agenda.add(new Contacto("Pepe", "698765432", "pepe@fp.es"));
        agenda.add(new Contacto("Teo", "981123456", "teo@fp.es"));
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String json = gson.toJson(agenda);
        System.out.println(json);

        System.out.println("\n=== 2. De JSON a lista ===");
        Type tipo = new TypeToken<List<Contacto>>() {}.getType();
        List<Contacto> recuperada = gson.fromJson(json, tipo);
        recuperada.add(new Contacto("Juan", "677889900", "juan@fp.es"));
        System.out.println(gson.toJson(recuperada));

        System.out.println("\n=== 3. Leer XML ===");
        String xml = """
                <agenda>
                  <contacto>
                    <nombre>Eva</nombre>
                    <telefono>611111111</telefono>
                    <correo>eva@fp.es</correo>
                  </contacto>
                  <contacto>
                    <nombre>Luis</nombre>
                    <telefono>622222222</telefono>
                    <correo>luis@fp.es</correo>
                  </contacto>
                  <contacto>
                    <nombre>Bea</nombre>
                    <telefono>633333333</telefono>
                    <correo>bea@fp.es</correo>
                  </contacto>
                </agenda>
                """;
        DocumentBuilder db = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document doc = db.parse(new InputSource(new StringReader(xml)));
        leerContactos(doc).forEach(c -> System.out.println(c));

        // 4. Modificar el teléfono de Eva y eliminar a Luis
        Element eva = (Element) doc.getElementsByTagName("contacto").item(0);
        eva.getElementsByTagName("telefono").item(0).setTextContent("699999999");
        Element luis = (Element) doc.getElementsByTagName("contacto").item(1);
        luis.getParentNode().removeChild(luis);

        System.out.println("\n=== 5. XML resultante ===");
        System.out.println(aTexto(doc));
    }
}
