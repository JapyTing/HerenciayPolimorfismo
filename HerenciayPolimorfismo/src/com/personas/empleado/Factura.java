package com.personas.empleado;

public class Factura implements PorPagar {
    private final String numeroPieza;
    private final String descripcion;
    private final int cantidad;
    private final double precioPorArticulo;

    public Factura(String numeroPieza, String descripcion, int cantidad, double precioPorArticulo) {
        this.numeroPieza = numeroPieza;
        this.descripcion = descripcion;
        if (cantidad < 0) throw new IllegalArgumentException("Cantidad >= 0");
        this.cantidad = cantidad;
        if (precioPorArticulo < 0.0) throw new IllegalArgumentException("Precio >= 0.0");
        this.precioPorArticulo = precioPorArticulo;
    }

    public String obtenerNumeroPieza() { return numeroPieza; }
    public String obtenerDescripcion() { return descripcion; }
    public int obtenerCantidad() { return cantidad; }
    public double obtenerPrecioPorArticulo() { return precioPorArticulo; }

    @Override
    public double obtenerMontoPago() {
        return obtenerCantidad() * obtenerPrecioPorArticulo();
    }

    @Override
    public String toString() {
        return String.format("factura:%nnumero de pieza: %s (%s)%ncantidad: %d; precio por articulo: $%.2f; monto: $%.2f",
            obtenerNumeroPieza(), obtenerDescripcion(), obtenerCantidad(), obtenerPrecioPorArticulo(), obtenerMontoPago());
    }
}
