package application.domain;

import java.math.BigDecimal;

public class OrderItem {
    private final Integer id;
    private final Product product;
    private final int quantity;
    private final BigDecimal price;

    public OrderItem(Integer id, Product product, int quantity) {
        if (product == null){
            throw new IllegalArgumentException("Produto informado está indefinido.");
        }
        validQuantity(quantity);
        this.id = id;
        this.product = product;
        this.quantity = quantity;
        this.price = product.getPrice();
    }

    public Integer getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    private void validQuantity(int quantity){
        if (quantity <= 0){
            throw new IllegalArgumentException("Informe uma quantidade positiva.");
        }
    }

    public BigDecimal calculateSubtotal(){
        return getPrice().multiply(BigDecimal.valueOf(getQuantity()));
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "id=" + id +
                ", product=" + product +
                ", quantity=" + quantity +
                ", price=" + price +
                '}';
    }
}
