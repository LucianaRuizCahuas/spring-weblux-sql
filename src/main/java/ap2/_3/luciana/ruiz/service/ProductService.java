package ap2._3.luciana.ruiz.service;

import ap2._3.luciana.ruiz.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {

    Flux<Product> findAll();

    Flux<Product> findAllWithInactive();

    Mono<Product> findById(Integer id);

    Mono<Product> save(Product product);

    Mono<Product> update(Integer id, Product product);

    Mono<Void> deleteLogical(Integer id);
}