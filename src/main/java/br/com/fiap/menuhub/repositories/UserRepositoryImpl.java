package br.com.fiap.menuhub.repositories;

import br.com.fiap.menuhub.entities.Address;
import br.com.fiap.menuhub.entities.User;
import br.com.fiap.menuhub.enums.UserType;
import br.com.fiap.menuhub.repositories.projections.UserCredentials;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public class UserRepositoryImpl implements  UserRepository {

    private static final Set<String> ALLOWED_EXISTS_FIELDS = Set.of("email", "username", "id");

    private final JdbcClient jdbcClient;

    public UserRepositoryImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public List<User> findByName(String name) {
        var query = "SELECT * FROM users WHERE name ILIKE :name";
        var pattern = "%" + name.trim() + "%";

        return this.jdbcClient
                .sql(query)
                .param("name", pattern)
                .query((rs, rowNum) -> {
                    Address address = new Address(
                            rs.getString("street_address"),
                            rs.getString("number_address"),
                            rs.getString("complement_address"),
                            rs.getString("city_address"),
                            rs.getString("state_address"),
                            rs.getString("zipcode_address")
                    );

                    return new User(
                            rs.getLong("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("username"),
                            rs.getString("password"),
                            rs.getObject("last_update", OffsetDateTime.class),
                            address,
                            UserType.fromCode(rs.getInt("user_type"))
                    );
                })
                .list();
    }

    @Override
    public Optional<UserCredentials> findCredentialsByUsername(String username) {
        return this.jdbcClient
                .sql("SELECT id, username, password FROM users WHERE username = :username")
                .param("username", username)
                .query((rs, rowNum) ->
                        new UserCredentials(
                                rs.getLong("id"),
                                rs.getString("username"),
                                rs.getString("password")
                        ))
                .optional();
    }

    @Override
    public int updatePasswordByUsername(String username, String encodedPassword, OffsetDateTime lastUpdate) {
        return this.jdbcClient
                .sql("UPDATE users SET password = :password, last_update = :lastUpdate WHERE username = :username")
                .param("password", encodedPassword)
                .param("lastUpdate", lastUpdate)
                .param("username", username.trim())
                .update();
    }

    @Override
    public User save(User user) {
        Long generatedId = this.jdbcClient
                .sql("INSERT INTO users " +
                        "(name, email, username, password, last_update, street_address, number_address, complement_address, city_address, state_address, zipcode_address, user_type) " +
                        "VALUES (:name, :email, :username, :password, :last_update, :street_address, :number_address, :complement_address, :city_address, :state_address, :zipcode_address, :user_type)" +
                        "RETURNING id;")
                .param("name", user.getName())
                .param("email", user.getEmail())
                .param("username", user.getUsername())
                .param("password", user.getPassword())
                .param("last_update", user.getLastUpdate())
                .param("street_address", user.getAddress().getStreet())
                .param("number_address", user.getAddress().getStreetNumber())
                .param("complement_address", user.getAddress().getComplement())
                .param("city_address", user.getAddress().getCity())
                .param("state_address", user.getAddress().getState())
                .param("zipcode_address", user.getAddress().getZipcode())
                .param("user_type", user.getUserType().getCode())
                .query(Long.class)
                .single();

        user.setId(generatedId);
        return user;
    }

    @Override
    public Integer update(User user, Long id) {
        return this.jdbcClient
                .sql("UPDATE users SET name = :name, email = :email, username = :username, last_update = :last_update, street_address = :street_address, " +
                        "number_address = :number_address, complement_address = :complement_address, city_address = :city_address, state_address = :state_address, zipcode_address = :zipcode_address, " +
                        "user_type = :user_type WHERE id = :id")
                .param("name", user.getName())
                .param("email", user.getEmail())
                .param("username", user.getUsername())
                .param("last_update", user.getLastUpdate())
                .param("street_address", user.getAddress().getStreet())
                .param("number_address", user.getAddress().getStreetNumber())
                .param("complement_address", user.getAddress().getComplement())
                .param("city_address", user.getAddress().getCity())
                .param("state_address", user.getAddress().getState())
                .param("zipcode_address", user.getAddress().getZipcode())
                .param("user_type", user.getUserType().getCode())
                .param("id", id)
                .update();
    }

    @Override
    public Integer delete(Long id) {
        return this.jdbcClient
                .sql("DELETE FROM users WHERE id = :id")
                .param("id", id)
                .update();
    }


    @Override
    public boolean exists(String field, Object value) {
        if (!ALLOWED_EXISTS_FIELDS.contains(field)) {
            throw new IllegalArgumentException("Unsupported field for existence check: " + field);
        }

        String sql = "SELECT EXISTS(SELECT 1 FROM users WHERE " + field + " = :value)";

        return this.jdbcClient
                .sql(sql)
                .param("value", value)
                .query(Boolean.class)
                .single();
    }

}
