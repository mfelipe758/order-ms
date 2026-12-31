package application.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CustomerTest {

    @Test
    public void rejectsNameBlank() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, " ", "felipe@email.com"));
        assertEquals("O nome informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void rejectsNameEmpty() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "", "felipe@email.com"));
        assertEquals("O nome informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void rejectsNameNull() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, null, "felipe@email.com"));
        assertEquals("O nome informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void rejectsEmailBlank() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Felipe", " "));
        assertEquals("O e-mail informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void rejectsEmailEmpty() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Felipe", ""));
        assertEquals("O e-mail informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void rejectsEmailNull() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Felipe", null));
        assertEquals("O e-mail informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void rejectsEmailWithoutAtSign() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Felipe", "felipe.com"));
        assertEquals("O e-mail informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void rejectsEmailWithWhitespace() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Felipe", "felipe@email. com"));
        assertEquals("O e-mail informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void rejectsEmailWithoutDot() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Felipe", "felipe@emailcom"));
        assertEquals("O e-mail informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void createsCustomerWithValidData() {
        Customer customer = new Customer(1, "Felipe", "felipe@email.com");

        assertEquals(1, customer.getId());
        assertEquals("Felipe", customer.getName());
        assertEquals("felipe@email.com", customer.getEmail());
    }

    @Test
    public void updatesNameWithValidValue(){
        Customer customer = new Customer(1, "Felipe", "felipe@email.com");
        customer.setName("Davi");

        assertEquals("Davi", customer.getName());
    }

    @Test
    public void updatesEmailWithValidValue(){
        Customer customer = new Customer(1, "Felipe", "felipe@email.com");
        customer.setEmail("davi@email.com");

        assertEquals("davi@email.com", customer.getEmail());
    }

    @Test
    public void rejectsInvalidNameOnUpdate() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Felipe", "felipe@email.com").setName(" "));
        assertEquals("O nome informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void rejectsInvalidEmailOnUpdate() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new Customer(1, "Felipe", "felipe@email.com").setEmail("felipe@emailcom"));
        assertEquals("O e-mail informado está no formato inválido. Por favor, revise!", exception.getMessage());
    }

    @Test
    public void preservesNameAfterInvalidUpdate() {

        Customer customer = new Customer(1, "Felipe", "felipe@email.com");

        var exception = assertThrows(IllegalArgumentException.class,
                () -> customer.setName(" "));
        assertEquals("O nome informado está no formato inválido. Por favor, revise!", exception.getMessage());

        assertEquals("Felipe", customer.getName());
    }

    @Test
    public void preservesEmailAfterInvalidUpdate() {

        Customer customer = new Customer(1, "Felipe", "felipe@email.com");

        var exception = assertThrows(IllegalArgumentException.class,
                () -> customer.setEmail("felipe@emailcom"));
        assertEquals("O e-mail informado está no formato inválido. Por favor, revise!", exception.getMessage());

        assertEquals("felipe@email.com", customer.getEmail());
    }
}
