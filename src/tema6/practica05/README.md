# Práctica 5: Agenda de contactos

**Antes de empezar:** añade Gson al proyecto (ver el [README del tema](../README.md)).

- **JSON:** `toJson()` convierte la lista en texto. Para recuperarla hace falta `TypeToken`, porque Gson necesita saber que es una lista de `Contacto`.
- **XML:** `DocumentBuilder` crea el árbol en memoria (`Document`), se modifica y `Transformer` lo vuelve a convertir en texto.
- Un nodo no se elimina a sí mismo: se le pide a su padre con `getParentNode().removeChild(nodo)`.
- El `main` declara `throws Exception` porque los métodos de XML lanzan excepciones verificadas (UD5).

En el XML final queda una línea en blanco donde estaba el contacto eliminado: era el salto de línea que lo separaba del siguiente.
