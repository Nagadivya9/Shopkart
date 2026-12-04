package com.learn.shopkart;

import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.simple.JdbcClient;

@Repository
public class JdbcProductRepository implements ProductRepository {

    private final JdbcClient client;

    public JdbcProductRepository(JdbcClient jdbcClient) {
        this.client=jdbcClient;
    }

    @Override
    public void save(String title) {
        client.sql("INSERT INTO products(title) VALUES(:title)")
                .param("title", title.toUpperCase())
                .update();

    }

}
