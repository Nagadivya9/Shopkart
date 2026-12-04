package com.learn.shopkart;

public class ProductService {

    private final ProductRepository repository;
    private final ProductTitleCleaner cleaner = new ProductTitleCleaner();

    public ProductService(ProductRepository productRepository) {
        this.repository=productRepository;
    }

    public void saveProduct(String title) {
        if(title == null || title.isBlank()) {
            return;
        }
        repository.save(cleaner.clean(title));
    }
}
