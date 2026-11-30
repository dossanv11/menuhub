package br.com.fiap.menuhub.repositories;

import br.com.fiap.menuhub.entities.User;

public interface UserRepository {
    User save(User user);
    Integer update(User user, Long id);
    boolean exists(String field, Object value);
    Integer delete(Long id);
}
