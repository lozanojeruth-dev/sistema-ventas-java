package com.ventas.service;
import com.ventas.model.Producto;
import com.ventas.model.Venta;

public class VentaService {
    
    public void procesarVenta(Venta venta, Producto producto, int cantidad) throws Exception {
        if (producto == null) {
            throw new Exception("Producto no existe");
        }
        if (cantidad <= 0) {
            throw new Exception("Cantidad debe ser mayor a 0");
        }
        if (producto.getStock() < cantidad) {
            throw new Exception("Stock insuficiente. Solo quedan " + producto.getStock());
        }
        venta.agregarItem(producto, cantidad);
    }
}