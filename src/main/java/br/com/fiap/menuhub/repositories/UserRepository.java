package br.com.fiap.menuhub.repositories;

import br.com.fiap.menuhub.entities.User;

import java.util.List;

public interface UserRepository {
    List<User> findByName(String name);
    User save(User user);
    Integer update(User user, Long id);
    boolean exists(String field, Object value);
    Integer delete(Long id);
}
