package com.laboratorioPT.streams.util;

import com.laboratorioPT.streams.model.Producto;

@FunctionalInterface
public interface ValidadorProducto {
    boolean validar(Producto producto);

    static ValidadorProducto precioPositivo() {
        return p -> p.getPrecio() > 0;
    }

    static ValidadorProducto stockMinimo(int minimo) {
        return p -> p.getStock() > minimo;
    }

    static ValidadorProducto activo() {
        return p -> p.getActivo();
    }

    default ValidadorProducto and(ValidadorProducto other) {
        return p -> this.validar(p) && other.validar(p);
    }
}
