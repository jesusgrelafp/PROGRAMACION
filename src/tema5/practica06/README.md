# Práctica 6: Puerta de coche

- `Puerta`: interfaz con `abrir()` y `cerrar()`.
- `PuertaBloqueable extends Puerta`: una interfaz puede extender a otra. Añade `bloquear()` y `desbloquear()`.
- `Alarma`: interfaz independiente.
- `ComponenteCoche`: clase normal con descripción, peso y coste.
- `PuertaCoche extends ComponenteCoche implements PuertaBloqueable, Alarma`: Java solo permite heredar de **una** clase, pero se pueden implementar **varias** interfaces.

Como `PuertaBloqueable` extiende `Puerta`, `PuertaCoche` está obligada a implementar los métodos de las dos.
Al final del `main` se ve que un objeto `PuertaCoche` se puede guardar en variables de tipo `Puerta`, `Alarma` o `ComponenteCoche`.
