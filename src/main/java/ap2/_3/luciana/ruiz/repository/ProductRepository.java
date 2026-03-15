package ap2._3.luciana.ruiz.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;

import ap2._3.luciana.ruiz.model.Product;
import reactor.core.publisher.Flux;

public interface ProductRepository extends ReactiveCrudRepository<Product, Integer> {

    // Busca todos los productos activos
    Flux<Product> findByActiveTrue();

    // Opcional: todos los productos (incluyendo inactivos)
    Flux<Product> findAll();
}