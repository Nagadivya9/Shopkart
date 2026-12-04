package com.learn.shopkart;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.postgresql.PostgreSQLContainer;
import static org.assertj.core.api.Assertions.assertThat;
import org.springframework.jdbc.core.simple.JdbcClient;

@Testcontainers
@SpringBootTest
public class JdbcProductRepositoryTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17-alpine");


    @Autowired
    JdbcProductRepository repository;

    @Autowired
    JdbcClient jdbcClient;

    @Test
    void savesProductIntoRealPostgres() {
        repository.save("Wireless mouse");

        Long count = jdbcClient.
        sql("SELECT COUNT(*) FROM products WHERE title = :title")
        .param("title", "WIRELESS MOUSE")
        .query(Long.class)
        .single();

        assertThat(count).isEqualTo(1L);
    }
}
