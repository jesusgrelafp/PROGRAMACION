package tema6.practica01;

/** Pareja de datos. K y V son los tipos de la clave y del valor. */
public class Par<K, V> {
    private K clave;
    private V valor;

    public Par(K clave, V valor) {
        this.clave = clave;
        this.valor = valor;
    }

    public K getClave() { return clave; }
    public V getValor() { return valor; }

    @Override
    public String toString() {
        return clave + " = " + valor;
    }
}
