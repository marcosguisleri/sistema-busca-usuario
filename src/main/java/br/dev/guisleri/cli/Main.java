package br.dev.guisleri.cli;

import br.dev.guisleri.model.User;
import br.dev.guisleri.repository.UserRepository;
import br.dev.guisleri.service.UserService;

public class Main {
    static void main()  {

        UserRepository userRepository = new UserRepository();
        UserService userService = new UserService(userRepository);

        IO.println(userService.viewUser(1));
        IO.println(userService.viewUser(4));

        try {
            User user = new User(1, "Marcos", null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            User user = new User(-1, "Marcos", "marcos@gmail.com");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

    }
}
