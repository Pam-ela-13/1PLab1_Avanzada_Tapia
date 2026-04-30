package com.laboratorioPT.streams;

import com.laboratorioPT.streams.model.Producto;
import com.laboratorioPT.streams.repository.ProductoRepository;
import com.laboratorioPT.streams.util.FormateadorProducto;
import com.laboratorioPT.streams.util.TransformadorProducto;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class StreamsApplication {

	public static void main(String[] args) {
		SpringApplication.run(StreamsApplication.class, args);
	}
	@Bean
	public CommandLineRunner dataLoader(ProductoRepository repo) {
		return args -> {
			// Carga de los 10 productos iniciales
			repo.saveAll(List.of(
					new Producto(null, "Laptop Pro", "Tecnologia", 1299.99, 15, true),
					new Producto(null, "Mouse Gamer", "Tecnologia", 49.99, 80, true),
					new Producto(null, "Teclado RGB", "Tecnologia", 89.99, 50, true),
					new Producto(null, "Escritorio", "Muebles", 450.00, 10, true),
					new Producto(null, "Silla Ergon.", "Muebles", 320.00, 8, true),
					new Producto(null, "Monitor 4K", "Tecnologia", 599.99, 25, true),
					new Producto(null, "Webcam HD", "Tecnologia", 79.99, 40, false),
					new Producto(null, "Librero", "Muebles", 180.00, 5, false),
					new Producto(null, "Audifonos BT", "Audio", 129.99, 30, true),
					new Producto(null, "Bocina JBL", "Audio", 199.99, 20, true)
			));

			System.out.println(" Datos cargados correctamente en H2.");

			// PRUEBA TUS INTERFACES (Verificación manual)
			List<Producto> productos = repo.findAll();
			if (!productos.isEmpty()) {
				Producto primero = productos.get(0);

				System.out.println("--- Prueba de Interfaces Funcionales ---");

				// Prueba: Transformar (Descuento del 10%)
				TransformadorProducto descuento = TransformadorProducto.aplicarDescuento(10.0);
				Producto conDescuento = descuento.transformar(primero);
				System.out.println("Precio original: 1299.99 | Con 10% descuento: " + conDescuento.getPrecio());

				// Prueba: Formatear (Resumen)
				FormateadorProducto fmt = FormateadorProducto.resumen();
				System.out.println("Formato Resumen: " + fmt.formatear(primero));

				System.out.println("----------------------------------------");
			}
		};
	}
}

