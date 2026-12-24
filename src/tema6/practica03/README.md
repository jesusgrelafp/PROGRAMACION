# Práctica 3: Validador

| Método | Expresión regular | Significado |
|---|---|---|
| `esDni` | `\d{8}[A-Z]` | Ocho dígitos y una mayúscula |
| `esTelefono` | `[6-9]\d{8}` | Un dígito del 6 al 9 y ocho dígitos más |
| `esMatricula` | `\d{4} ?[B-DF-HJ-NP-TV-Z]{3}` | Cuatro dígitos, espacio opcional y tres consonantes |
| `extraerFechas` | `\d{2}/\d{2}/\d{4}` | Fecha con formato dd/mm/aaaa |
| `ocultarCorreos` | `[\w.]+@` | Letras, dígitos, guion bajo o puntos antes de la arroba |

En el código Java, cada barra se escribe doble: `"\\d{8}[A-Z]"`.

- `matches()` exige que **toda** la cadena cumpla el patrón.
- `find()` busca apariciones **dentro** de un texto más largo.
- `iniciales()` usa `StringBuilder` porque construye el texto dentro de un bucle.

Las expresiones solo comprueban el **formato**: `esDni` no calcula si la letra es la que corresponde, y `extraerFechas` aceptaría 99/99/2027.
