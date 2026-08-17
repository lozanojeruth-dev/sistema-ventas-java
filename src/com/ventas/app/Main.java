package com.ventas.app;
import com.ventas.model.Producto;
import com.ventas.model.Venta;
import com.ventas.service.InventarioService;
import com.ventas.service.VentaService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        InventarioService inventario = new InventarioService();
        VentaService ventas = new VentaService();

        System.out.println("=== SISTEMA DE VENTAS ===");
        System.out.print("Nombre del cliente: ");
        String cliente = sc.nextLine();
        Venta ventaActual = new Venta(cliente);

        String cod;
        do {
            inventario.mostrarInventario();
            System.out.println("\nBoleta actual: S/ " + String.format("%.2f", ventaActual.getTotal()));
            System.out.print("Ingrese codigo producto (ENTER para terminar): ");
            cod = sc.nextLine();
            if (cod.isEmpty()) break;

            System.out.print("Cantidad: ");
            try {
                int cant = Integer.parseInt(sc.nextLine());
                Producto p = inventario.buscar(cod);
                ventas.procesarVenta(ventaActual, p, cant);
                System.out.println("Agregado correctamente");
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (true);

        System.out.println("\n" + ventaActual.toString());
        System.out.println("Gracias por su compra!");
    }
}