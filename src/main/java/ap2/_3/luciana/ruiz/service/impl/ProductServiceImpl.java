package ap2._3.luciana.ruiz.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ap2._3.luciana.ruiz.model.Product;
import ap2._3.luciana.ruiz.repository.ProductRepository;
import ap2._3.luciana.ruiz.service.ProductService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Autowired
    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public Flux<Product> findAll() {
        return repository.findByActiveTrue();
    }

    @Override
    public Flux<Product> findAllWithInactive() {
        return repository.findAll();
    }

    @Override
    public Mono<Product> findById(Integer id) {
        return repository.findById(id);
    }

    @Override
    public Mono<Product> save(Product product) {
        product.setActive(true);
        return repository.save(product);
    }

    @Override
    public Mono<Product> update(Integer id, Product product) {
        return repository.findById(id)
                .flatMap(existing -> {

    
                    if (product.getName() != null) {
                        existing.setName(product.getName());
                    }
                    if (product.getDescription() != null) {
                        existing.setDescription(product.getDescription());
                    }
                    if (product.getPrice() != null) {
                        existing.setPrice(product.getPrice());
                    }
                    if (product.getStock() != null) {
                        existing.setStock(product.getStock());
                    }
                    if (product.getBrand() != null) {
                        existing.setBrand(product.getBrand());
                    }
                    if (product.getCategory() != null) {
                        existing.setCategory(product.getCategory());
                    }
                    if (product.getModel() != null) {
                        existing.setModel(product.getModel());
                    }
                    if (product.getImageUrl() != null) {
                        existing.setImageUrl(product.getImageUrl());
                    }
                    if (product.getColor() != null) {
                        existing.setColor(product.getColor());
                    }
                    if (product.getRam() != null) {
                        existing.setRam(product.getRam());
                    }
                    if (product.getStorage() != null) {
                        existing.setStorage(product.getStorage());
                    }
                    if (product.getScreenSize() != null) {
                        existing.setScreenSize(product.getScreenSize());
                    }
                    if (product.getActive() != null) {
                        existing.setActive(product.getActive());
                    }

                    return repository.save(existing);
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado con id: " + id)));
    }

    @Override
    public Mono<Void> deleteLogical(Integer id) {
        return repository.findById(id)
                .flatMap(existing -> {
                    existing.setActive(false);
                    return repository.save(existing).then();
                })
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado con id: " + id)));
    }
}