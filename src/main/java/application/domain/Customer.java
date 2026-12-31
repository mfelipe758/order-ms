package application.domain;

public class Customer {
    private Integer id;
    private String name;
    private String email;

    public Customer(Integer id, String name, String email) {
        validateName(name);
        validateEmail(email);
        this.id = id;
        this.name = name;
        this.email = email;
    }

    private void validateName(String name){
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("O nome informado está no formato inválido. Por favor, revise!");
        }
    }

    private void validateEmail(String email){
        if (email == null || email.isBlank() || !email.contains("@") || email.contains(" ") || !email.contains(".")){
            throw new IllegalArgumentException("O e-mail informado está no formato inválido. Por favor, revise!");
        }
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        validateName(name);
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validateEmail(email);
        this.email = email;
    }
}
