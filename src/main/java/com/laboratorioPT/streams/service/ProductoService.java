package com.laboratorioPT.streams.service;

import com.laboratorioPT.streams.model.Producto;
import com.laboratorioPT.streams.repository.ProductoRepository;
import com.laboratorioPT.streams.util.FormateadorProducto;
import com.laboratorioPT.streams.util.TransformadorProducto;
import com.laboratorioPT.streams.util.ValidadorProducto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductoService {
    private final ProductoRepository repo;
    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }
    // --- Fase 2: Filtrado ---
    public List<Producto> obtenerProductosValidos() {
        ValidadorProducto filtro = ValidadorProducto.precioPositivo()
                .and(ValidadorProducto.activo());
        return repo.findAll().stream()
                .filter(filtro::validar)
                .collect(Collectors.toList());
    }
    // --- Fase 3: Transformación ---
    public List<Producto> aplicarDescuentoTecnologia(double porcentaje) {
        return repo.findAll().stream()
                .filter(p -> p.getCategoria().equalsIgnoreCase("Tecnologia"))
                .map(p -> TransformadorProducto.aplicarDescuento(porcentaje).transformar(p))
                .collect(Collectors.toList());
    }
    // --- Fase 4: Agrupación ---
    public Map<String, List<String>> generarCatalogoAgrupado() {
        return repo.findAll().stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.mapping(
                                p -> FormateadorProducto.resumen().formatear(p),
                                Collectors.toList()
                        )
                ));
    }
}