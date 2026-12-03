/*
 * Estudiante: Romero Jostin
 * NRC: 37712
 * Fecha: 03/12/2026
 * Ejercicio: Venta de entradas al cine - Biblioteca
 */

package Biblioteca;

public class CineS {

    public static void mostrarTitulo() {
        System.out.println("       CINE ESPE - TICKET");
    }
    public static double calcularSubtotal(int entradas, double precio) {
        return entradas * precio;
    }
    public static boolean tieneDescuento(int entradas) {
        return entradas >= 5;
    }
    public static double calcularDescuento(double subtotal, int entradas) {
        if (tieneDescuento(entradas)) {
            return subtotal * 0.10;
        }
        return 0;
    }
    public static int calcularPuntos(double total) {
        return (int) (total / 5);
    }
    public static void mostrarTicket(String nombre, double subtotal,
            double descuento, double total, int puntos) {

        mostrarTitulo();

        System.out.println("Cliente: " + nombre);
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Descuento: $%.2f%n", descuento);
        System.out.printf("Total a pagar: $%.2f%n", total);
        System.out.println("Puntos ganados: " + puntos);
    }
}