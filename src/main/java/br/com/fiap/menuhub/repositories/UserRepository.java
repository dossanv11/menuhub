package br.com.fiap.menuhub.repositories;

import br.com.fiap.menuhub.entities.User;

public interface UserRepository {
    User save(User user);
    boolean exists(String field, String value);
}
