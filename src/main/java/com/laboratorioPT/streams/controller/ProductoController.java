package com.laboratorioPT.streams.controller;

import com.laboratorioPT.streams.model.Producto;
import com.laboratorioPT.streams.service.ProductoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }
    // Endpoint 1: Obtener todos los productos válidos (activos y precio > 0)
    @GetMapping
    public List<Producto> obtenerProductosValidos() {
        return service.obtenerProductosValidos();
    }
    // Endpoint 2: Aplicar descuento a productos de tecnología
    @GetMapping("/tecnologia-descuento")
    public List<Producto> obtenerTecnologiaConDescuento() {
        return service.aplicarDescuentoTecnologia(10.0);
    }
    // Endpoint 3: Obtener catálogo agrupado por categoría
    @GetMapping("/catalogo-agrupado")
    public Map<String, List<String>> obtenerCatalogoAgrupado() {
        return service.generarCatalogoAgrupado();
    }
}