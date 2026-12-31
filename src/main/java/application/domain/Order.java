package application.domain;

import application.domain.enums.OrderStatus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private Integer id;
    private Customer customer;
    private List<OrderItem> itens = new ArrayList<>();
    private Date creationDate = new Date();
    private OrderStatus status;

    public Order(Integer id, Customer customer, Date creationDate, List<OrderItem> itens) {
        this.status = OrderStatus.OPEN;
        if ((itens != null)) {
            itens.forEach(this::addProduct);
        }
        this.id = id;
        this.customer = customer;
        this.creationDate = creationDate;
    }

    public BigDecimal calculateTotal(){
        return getItens()
                .stream()
                .map(OrderItem::calculateSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void addProduct(OrderItem product){
        if (getStatus() == OrderStatus.COMPLETED){
            throw new IllegalArgumentException("O pedido está finalizado, produto " + product.getProduct().getName() + " não adicionado.");
        }
        if (product == null){
            throw new IllegalArgumentException("Produto não pode ser nulo.");
        }
        itens.add(product);
    }

    public void finalizeOrder(){
        if (status == OrderStatus.COMPLETED){
            throw new IllegalStateException("O pedido já está finalizado!");
        }
        if (itens.isEmpty()){
            throw new IllegalArgumentException("O pedido não pode ser finalizado sem itens!");
        }
        setStatus(OrderStatus.COMPLETED);
    }

    public Integer getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public List<OrderItem> getItens() {
        return List.copyOf(itens);
    }

    public OrderStatus getStatus() {
        return status;
    }

    private void setStatus(OrderStatus status) {
        this.status = status;
    }

    public BigDecimal getTotal() {
        return calculateTotal();
    }
}
