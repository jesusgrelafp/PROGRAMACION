# Práctica 7: Alarma (herencia y composición)

| Relación | Tipo | Cómo se programa |
|---|---|---|
| Alarma **tiene un** Sensor | Composición | atributo `Sensor sensor` |
| Alarma **tiene un** Timbre | Composición | atributo `Timbre timbre` |
| AlarmaLuminosa **es una** Alarma | Herencia | `extends Alarma` |
| AlarmaLuminosa **tiene una** Luz | Composición | atributo `Luz luz` |

Para no duplicar código, `AlarmaLuminosa.comprobar()` llama a `super.comprobar()`, que gestiona el timbre, y después solo añade lo de la luz.
El método del padre devuelve `true` o `false` para que la hija sepa si la alarma ha saltado.
