# Práctica 3: Concesionario

Cada subclase sobrescribe `getPrecioVenta()` partiendo de `super.getPrecioVenta()`.
Al recorrer el `ArrayList<Coche>`, cada objeto ejecuta su propia versión del método (polimorfismo).

Salida esperada:

```
Coche rojo (180 km/h)                 15000,00 €
Camion blanco (110 km/h)              54000,00 €
Camion gris (120 km/h)                32000,00 €
Ford azul (190 km/h) del año 2024     20500,00 €
Sedan negro (200 km/h)                28500,00 €
Sedan verde (185 km/h)                22500,00 €
TOTAL                                172500,00 €
```

El separador decimal (coma o punto) depende de la configuración regional del equipo.
