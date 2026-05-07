package br.dev.guisleri.repository;

import br.dev.guisleri.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {

    private List<User> userList = new ArrayList<>();

    public UserRepository() {
        User user2 = new User(2, "Marcos", "marcos@dev.com");
        User user3 = new User(3, "Gustavo", "gustavo@dev.com");
        User user1 = new User(1, "Guisleri", "guisleri@dev.com");

        userList.add(user1);
        userList.add(user2);
        userList.add(user3);
    }

    public Optional<User> findById(int id) {
        return userList.stream().filter(user -> user.getId() == id).findFirst();
    }

    public Optional<User> findByEmail(String email) {
        return userList.stream().filter(user -> user.getEmail().equals(email)).findFirst();
    }

}
