package paquete;

class NodoDoble {
    String dato;
    NodoDoble sig;
    NodoDoble ant;

    public NodoDoble(String d) {
        dato = d;
        sig = null;
        ant = null;
    }
}
