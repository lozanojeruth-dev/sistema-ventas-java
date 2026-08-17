package com.ventas.model;
import java.util.ArrayList;
import java.util.List;

public class Venta {
    private static int contador = 1;
    private int id;
    private String cliente;
    private List<Producto> productos = new ArrayList<Producto>();
    private List<Integer> cantidades = new ArrayList<Integer>();
    private double total;

    public Venta(String cliente) {
        this.id = contador++;
        this.cliente = cliente;
    }

    public void agregarItem(Producto p, int cantidad) {
        productos.add(p);
        cantidades.add(cantidad);
        total += p.getPrecio() * cantidad;
        p.setStock(p.getStock() - cantidad);
    }

    public double getTotal() { return total; }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- BOLETA Nro ").append(id).append(" ---\n");
        sb.append("Cliente: ").append(cliente).append("\n");
        for (int i = 0; i < productos.size(); i++) {
            Producto p = productos.get(i);
            int cant = cantidades.get(i);
            sb.append(p.getNombre()).append(" x").append(cant).append(" = S/ ").append(p.getPrecio() * cant).append("\n");
        }
        sb.append("TOTAL: S/ ").append(String.format("%.2f", total));
        return sb.toString();
    }
}