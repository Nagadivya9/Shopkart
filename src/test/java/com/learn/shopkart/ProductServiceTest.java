package com.learn.shopkart;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    ProductRepository productRepository;

    @Test
    void saveCleanedTitle() {
        ProductService service = new ProductService(productRepository);

        service.saveProduct("  wireless mouse ");

        verify(productRepository).save("Wireless mouse");
    }

    @Test
    void saveEmptyTitle() {
        ProductService service = new ProductService(productRepository);

        service.saveProduct("   ");

        verify(productRepository, never()).save(anyString());
    }

    @Test
    void saveNullTitle() {
        ProductService service = new ProductService(productRepository);

        service.saveProduct(null);

        verify(productRepository, never()).save(anyString());
    }
}
