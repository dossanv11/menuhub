package br.com.fiap.menuhub.repositories;

import br.com.fiap.menuhub.entities.User;
import br.com.fiap.menuhub.repositories.projections.UserCredentials;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

public interface UserRepository {
    List<User> findByName(String name);
    Optional<UserCredentials> findCredentialsByUsername(String username);
    int updatePasswordByUsername(String username, String password, OffsetDateTime lastUpdate);
    User save(User user);
    Integer update(User user, Long id);
    boolean exists(String field, Object value);
    Integer delete(Long id);
}
