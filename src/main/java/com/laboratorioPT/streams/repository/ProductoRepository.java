package com.laboratorioPT.streams.repository;

import com.laboratorioPT.streams.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Al extender JpaRepository, ya heredas métodos como:
    // .findAll(), .save(), .saveAll(), .findById(), etc.
}
