/*
 * Estudiante: Romero Jostin
 * NRC: 37712
 * Fecha: 03/12/2026
 */

import java.util.Scanner;
import java.util.Locale;
import Biblioteca.CineS;

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de entradas: ");
        int entradas = sc.nextInt();

        System.out.print("Precio de cada entrada: ");
        double precio = sc.nextDouble();

        if (entradas <= 0 || precio <= 0 || !Double.isFinite(precio)) {
            System.out.println("Cantidad o precio no valido.");
            sc.close();
            return;
        }

        double subtotal = CineS.calcularSubtotal(entradas, precio);
        double descuento = CineS.calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;
        int puntos = CineS.calcularPuntos(total);

        System.out.println();

        CineS.mostrarTicket(nombre, subtotal, descuento, total, puntos);

        sc.close();
    }
}