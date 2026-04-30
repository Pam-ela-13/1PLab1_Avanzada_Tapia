package com.laboratorioPT.streams.util;

import com.laboratorioPT.streams.model.Producto;

@FunctionalInterface
public interface TransformadorProducto {
    Producto transformar(Producto producto);

    static TransformadorProducto aplicarDescuento(double porcentaje) {
        return p -> {
            double nuevoPrecio = p.getPrecio() * (1 - (porcentaje / 100));
            p.setPrecio(nuevoPrecio);
            return p;
        };
    }

    static TransformadorProducto desactivar() {
        return p -> {
            p.setActivo(false);
            return p;
        };
    }
}
