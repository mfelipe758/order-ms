package application.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OrderItemTest {

    @Test
    void rejectsNegativeQuantity() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new OrderItem(1, new Product(1, "Teclado", new BigDecimal("1.00")), -1));
        assertEquals("Informe uma quantidade positiva.", exception.getMessage());
    }

    @Test
    void rejectsZeroQuantity() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new OrderItem(1, new Product(1, "Teclado", new BigDecimal("1.00")), 0));
        assertEquals("Informe uma quantidade positiva.", exception.getMessage());
    }

    @Test
    void rejectsNegativeQuantityBySetQuantity() {
        OrderItem orderItem = new OrderItem(1, new Product(1, "Teclado", new BigDecimal("1.00")), 1);
        var exception = assertThrows(IllegalArgumentException.class,
                () -> orderItem.setQuantity(-1));
        assertEquals("Informe uma quantidade positiva.", exception.getMessage());
        assertEquals(1, orderItem.getQuantity());
    }

    @Test
    void rejectsZeroQuantityBySetQuantity() {
        OrderItem orderItem = new OrderItem(1, new Product(1, "Teclado", new BigDecimal("1.00")), 1);
        var exception = assertThrows(IllegalArgumentException.class,
                () -> orderItem.setQuantity(0));
        assertEquals("Informe uma quantidade positiva.", exception.getMessage());
        assertEquals(1, orderItem.getQuantity());
    }

    @Test
    void acceptedPositiveQuantity() {
        OrderItem orderItem = new OrderItem(1, new Product(1, "Teclado", new BigDecimal("1.00")), 1);
        assertEquals(1, orderItem.getQuantity());
    }

    @Test
    void rejectsNullProductConstructor(){
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new OrderItem(1, null, 1));

        assertEquals("Produto informado está indefinido.", exception.getMessage());
    }

    @Test
    void calculateSubtotalValid(){
        OrderItem orderItem = new OrderItem(1, new Product(1, "Teclado", new BigDecimal("100.00")), 2);
        assertEquals(new BigDecimal("200.00"), orderItem.calculateSubtotal());
    }

    @Test
    void keepsOriginalPriceWhenProductPriceChanges(){
        Product product = new Product(1, "Teclado", new BigDecimal("100.00"));
        OrderItem orderItem = new OrderItem(1, product, 2);
        product.setPrice(new BigDecimal("200.00"));
        assertEquals(new BigDecimal("200.00"), orderItem.calculateSubtotal());
    }

    @Test
    void recalculatesSubtotalWhenQuantityChanges(){
        OrderItem orderItem = new OrderItem(1, new Product(1, "Teclado", new BigDecimal("100.00")), 2);
        orderItem.setQuantity(4);
        assertEquals(new BigDecimal("400.00"), orderItem.calculateSubtotal());
    }
}
