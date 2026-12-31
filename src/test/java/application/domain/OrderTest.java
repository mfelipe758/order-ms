package application.domain;


import application.domain.enums.OrderStatus;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OrderTest {

    @Test
    public void createsOrderWithOpenStatus(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of()
        );
        assertEquals(OrderStatus.OPEN, order.getStatus());
    }

    @Test
    public void addsValidOrderItem(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of(new OrderItem(1, new Product(1, "mouse", new BigDecimal("100")), 10))
        );
        order.addProduct(new OrderItem(2, new Product(2, "teclado", new BigDecimal("200")), 10));

        assertEquals(2, order.getItens().size());
    }

    @Test
    public void rejectsNullOrderItem(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of(new OrderItem(1, new Product(1, "mouse", new BigDecimal("100")), 10))
        );
        var exception = assertThrows(IllegalArgumentException.class,  () -> order.addProduct(null));

        assertEquals("Produto não pode ser nulo.", exception.getMessage());
    }

    @Test
    public void calculatesTotalOfEmptyOrder(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of());

        assertEquals(BigDecimal.ZERO, order.calculateTotal());
    }

    @Test
    public void rejectsCompletionOfEmptyOrder(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of());

        var exception = assertThrows(IllegalArgumentException.class, order::finalizeOrder);

        assertEquals("O pedido não pode ser finalizado sem itens!", exception.getMessage());
    }

    @Test
    public void calculatesTotalWithMultipleItems(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of(new OrderItem(1, new Product(1, "mouse", new BigDecimal("100")), 2),
                        (new OrderItem(2, new Product(2, "teclado", new BigDecimal("100")), 3)))
        );
        assertEquals(new BigDecimal("500"), order.calculateTotal());
    }

    @Test
    public void completesOrderWithValidItems(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of(new OrderItem(1, new Product(1, "mouse", new BigDecimal("100")), 2),
                        (new OrderItem(2, new Product(2, "teclado", new BigDecimal("100")), 3)))
        );
        order.finalizeOrder();

        assertEquals(OrderStatus.COMPLETED, order.getStatus());
    }

    @Test
    public void rejectsAddingItemToCompletedOrder(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of(new OrderItem(1, new Product(1, "mouse", new BigDecimal("100")), 2),
                        (new OrderItem(2, new Product(2, "teclado", new BigDecimal("100")), 3)))
        );
        order.finalizeOrder();
        var exception = assertThrows(IllegalArgumentException.class, () ->
                order.addProduct(
                        new OrderItem(1, new Product(3, "notebook", new BigDecimal("100")), 1)));

        assertEquals("O pedido está finalizado, produto notebook não adicionado.", exception.getMessage());
    }

    @Test
    public void preventsExternalModificationOfItemList(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of(new OrderItem(1, new Product(1, "mouse", new BigDecimal("100")), 2),
                        (new OrderItem(2, new Product(2, "teclado", new BigDecimal("100")), 3)))
        );
        assertThrows(UnsupportedOperationException.class, () ->
                order.getItens().add(
                        new OrderItem(3, new Product(3, "notebook", new BigDecimal("100")), 1)));

        assertEquals(2, order.getItens().size());
    }

    @Test
    public void preservesCompletedOrderTotalAfterExternalItemChange(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of(new OrderItem(1, new Product(1, "mouse", new BigDecimal("100")), 2))
        );
        order.finalizeOrder();

        order.getItens().getFirst().setQuantity(5);

        assertEquals(new BigDecimal("200"), order.calculateTotal());
    }

    @Test
    public void rejectsCompletingOrderTwice(){
        Order order = new Order(
                1,
                new Customer(1, "Felipe", "felipe@email.com"),
                new Date(),
                List.of(new OrderItem(1, new Product(1, "mouse", new BigDecimal("100")), 2))
        );
        order.finalizeOrder();

        var exception = assertThrows(IllegalStateException.class, order::finalizeOrder);

        assertEquals("O pedido já está finalizado!", exception.getMessage());
    }
}
