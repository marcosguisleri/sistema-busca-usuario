package br.dev.guisleri.service;

import br.dev.guisleri.model.User;
import br.dev.guisleri.repository.UserRepository;

import java.util.Optional;

public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String viewUser(int id) {
        Optional<User> user = userRepository.findById(id);

        if (user.isPresent()) {
            return user.get().toString();
        }

        return "User not found!";
    }

    public String getName(int id) {
        Optional<User> user = userRepository.findById(id);

        if (user.isPresent()) {
            return user.get().getName();
        }

        return "Unknown!";
    }

}
