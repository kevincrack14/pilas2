package paquete;

import javax.swing.JOptionPane;

public class PilasListaDoble {
    public static void main(String[] args) {
        NodoDoble tope = null;
        NodoDoble base = null;
        byte op = 0;

        while (op != 6) {
            op = Byte.parseByte(JOptionPane.showInputDialog("""
                    Digite una opción:
                    1. Insertar (Push)
                    2. Eliminar (Pop)
                    3. Mostrar pila (de arriba a abajo)
                    4. Mostrar desde la base (de abajo hacia arriba)
                    5. Insertar entre dos valores
                    6. Salir
                    """));

            switch (op) {
                case 1 -> {
                    String valor = JOptionPane.showInputDialog("Digite el valor (String):");
                    NodoDoble nuevo = new NodoDoble(valor);

                    if (tope == null) {
                        tope = nuevo;
                        base = nuevo;
                    } else {
                        nuevo.ant = tope;
                        tope.sig = nuevo;
                        tope = nuevo;
                    }
                }

                case 2 -> {
                    if (tope != null) {
                        JOptionPane.showMessageDialog(null, "Se eliminó: " + tope.dato);
                        tope = tope.ant;
                        if (tope != null)
                            tope.sig = null;
                        else
                            base = null;
                    } else {
                        JOptionPane.showMessageDialog(null, "Underflow - pila vacía");
                    }
                }

                case 3 -> {
                    if (tope != null) {
                        NodoDoble aux = tope;
                        String salida = "Contenido de la pila (de arriba a abajo):\n";
                        while (aux != null) {
                            salida += aux.dato + "\n";
                            aux = aux.ant;
                        }
                        JOptionPane.showMessageDialog(null, salida);
                    } else {
                        JOptionPane.showMessageDialog(null, "Pila vacía");
                    }
                }

                case 4 -> {
                    if (base != null) {
                        NodoDoble aux = base;
                        String salida = "Contenido desde la base:\n";
                        while (aux != null) {
                            salida += aux.dato + "\n";
                            aux = aux.sig;
                        }
                        JOptionPane.showMessageDialog(null, salida);
                    } else {
                        JOptionPane.showMessageDialog(null, "Pila vacía");
                    }
                }

                case 5 -> {
                    if (base == null || base == tope) {
                        JOptionPane.showMessageDialog(null, "Debe haber al menos dos nodos para insertar en medio.");
                    } else {
                        String antes = JOptionPane.showInputDialog("Ingrese el valor *antes del cual* quiere insertar:");
                        String nuevoValor = JOptionPane.showInputDialog("Ingrese el nuevo valor a insertar:");

                        NodoDoble actual = base;
                        boolean encontrado = false;

                        while (actual != null) {
                            if (actual.dato.equals(antes)) {
                                NodoDoble nuevo = new NodoDoble(nuevoValor);
                                NodoDoble anterior = actual.ant;

                                nuevo.sig = actual;
                                nuevo.ant = anterior;
                                actual.ant = nuevo;

                                if (anterior != null)
                                    anterior.sig = nuevo;
                                else
                                    base = nuevo; // si insertamos al inicio

                                JOptionPane.showMessageDialog(null, "Nodo insertado correctamente antes de " + antes);
                                encontrado = true;
                                break;
                            }
                            actual = actual.sig;
                        }

                        if (!encontrado) {
                            JOptionPane.showMessageDialog(null, "No se encontró el valor especificado.");
                        }
                    }
                }

                case 6 -> JOptionPane.showMessageDialog(null, "Gracias, programa finalizado");

                default -> JOptionPane.showMessageDialog(null, "Opción no válida");
            }
        }
    }
}

