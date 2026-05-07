package br.dev.guisleri.model;

public class User {

    private int id;
    private String name;
    private String email;

    public User(int id, String name, String email) {
        if (id < 0) {
            throw new IllegalArgumentException("Id cannot be negative!");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank!");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or blank!");
        }

        this.id = id;
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return "\nID: %d | Nome: %s | Email: %s"
                .formatted(id, name, email);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
