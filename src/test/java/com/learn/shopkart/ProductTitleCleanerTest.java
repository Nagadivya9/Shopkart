package com.learn.shopkart;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ProductTitleCleanerTest {

    @Test
    void trimsSpacesAndCapitalizesFirstLetter() {
        ProductTitleCleaner cleaner = new ProductTitleCleaner();

        String result = cleaner.clean("  wireless mouse ");

        assertThat(result).isEqualTo("Wireless mouse");
    }

    @Test
    void handlesEmptyString() {
        ProductTitleCleaner cleaner = new ProductTitleCleaner();

        String result = cleaner.clean("   ");

        assertThat(result).isEqualTo("");
    }

    @Test
    void handlesNull() {
        ProductTitleCleaner cleaner = new ProductTitleCleaner();

        String result = cleaner.clean(null);

        assertThat(result).isEqualTo("");
    }
}