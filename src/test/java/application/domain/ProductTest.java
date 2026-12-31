package application.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductTest {

    @Test
    void rejectsNegativePrice() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "Teclado", new BigDecimal("-1.00")));
        assertEquals("Preço informado está indefinido ou negativo. Por favor, revise!", exception.getMessage());
    }

    @Test
    void rejectsNegativePriceBySetPrice() {
        Product product = new Product(1, "Teclado", new BigDecimal("1.00"));

        var exception = assertThrows(IllegalArgumentException.class, () -> product.setPrice(new BigDecimal("-1.00")));
        assertEquals("Preço informado está indefinido ou negativo. Por favor, revise!", exception.getMessage());
        assertEquals(new BigDecimal("1.00"), product.getPrice());
    }

    @Test
    void rejectsNullPriceBySetPrice() {
        Product product = new Product(1, "Teclado", new BigDecimal("1.00"));

        var exception = assertThrows(IllegalArgumentException.class, () -> product.setPrice(null));
        assertEquals("Preço informado está indefinido ou negativo. Por favor, revise!", exception.getMessage());
        assertEquals(new BigDecimal("1.00"), product.getPrice());
    }

    @Test
    void rejectsNullPrice() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Product(1, "Teclado", null));
        assertEquals("Preço informado está indefinido ou negativo. Por favor, revise!", exception.getMessage());
    }

    @Test
    void acceptsZeroPrice() {
        Product product = new Product(1, "Teclado", BigDecimal.ZERO);

        assertEquals(BigDecimal.ZERO, product.getPrice());
    }

    @Test
    void acceptsPositivePrice() {
        Product product = new Product(1, "Teclado", BigDecimal.ZERO);

        product.setPrice(new BigDecimal("10.00"));

        assertEquals(new BigDecimal("10.00"), product.getPrice());
    }
}
