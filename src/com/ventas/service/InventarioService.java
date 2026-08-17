package com.ventas.service;
import com.ventas.model.Producto;
import java.util.HashMap;
import java.util.Map;

public class InventarioService {
    private Map<String, Producto> inventario = new HashMap<String, Producto>();

    public InventarioService() {
        // Stock inicial
        agregar(new Producto("P001", "Laptop HP", 2500.00, 10));
        agregar(new Producto("P002", "Mouse Logitech", 45.50, 50));
        agregar(new Producto("P003", "Teclado Mecanico", 120.00, 30));
        agregar(new Producto("P004", "Monitor 24\"", 480.00, 15));
    }

    public void agregar(Producto p) {
        inventario.put(p.getCodigo(), p);
    }

    public Producto buscar(String codigo) {
        return inventario.get(codigo);
    }

    public void mostrarInventario() {
        System.out.println("\n--- INVENTARIO ACTUAL ---");
        for (Producto p : inventario.values()) {
            System.out.println(p);
        }
    }
}