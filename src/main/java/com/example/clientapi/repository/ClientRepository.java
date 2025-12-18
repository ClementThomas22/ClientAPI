package com.example.clientapi.repository;

import com.example.clientapi.entity.ClientEntity;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ClientRepository {

  private final NamedParameterJdbcTemplate jdbcTemplate;

  public ClientRepository(NamedParameterJdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  private final static String SQL_INSERT_CLIENT = "INSERT INTO client "
    + "(first_name, last_name, email, password) "
    + "VALUES (:firstName, :lastName, :email, :password)";

  private final static String SQL_CHECK_EMAIL_EXISTS = "SELECT COUNT(*) FROM client WHERE email = :email";

  private final static String SQL_GET_CLIENT_BY_ID = "SELECT id, first_name, last_name, email, password FROM client WHERE id = :id";

  private final static String SQL_GET_CLIENT_BY_EMAIL = "SELECT id, first_name, last_name, email, password FROM client WHERE email = :email";

  public ClientEntity addClient(ClientEntity client) {
    Map<String, Object> params = new HashMap<>();
    params.put("firstName", client.getFirstName());
    params.put("lastName", client.getLastName());
    params.put("email", client.getEmail());
    params.put("password", client.getPassword());

    KeyHolder keyHolder = new GeneratedKeyHolder();
    jdbcTemplate.update(SQL_INSERT_CLIENT, new org.springframework.jdbc.core.namedparam.MapSqlParameterSource(params), keyHolder);

    client.setId(keyHolder.getKey().intValue());
    return client;
  }

  public boolean emailExists(String email) {
    Map<String, Object> params = new HashMap<>();
    params.put("email", email);
    Integer count = jdbcTemplate.queryForObject(SQL_CHECK_EMAIL_EXISTS, params, Integer.class);
    return count != null && count > 0;
  }

  public ClientEntity getClientById(Integer id) {
    Map<String, Object> params = new HashMap<>();
    params.put("id", id);

    return jdbcTemplate.queryForObject(SQL_GET_CLIENT_BY_ID, params, (rs, rowNum) -> {
      ClientEntity client = new ClientEntity();
      client.setId(rs.getInt("id"));
      client.setFirstName(rs.getString("first_name"));
      client.setLastName(rs.getString("last_name"));
      client.setEmail(rs.getString("email"));
      client.setPassword(rs.getString("password"));
      return client;
    });
  }

  public ClientEntity getClientByEmail(String email) {
    Map<String, Object> params = new HashMap<>();
    params.put("email", email);

    try {
      return jdbcTemplate.queryForObject(SQL_GET_CLIENT_BY_EMAIL, params, (rs, rowNum) -> {
        ClientEntity client = new ClientEntity();
        client.setId(rs.getInt("id"));
        client.setFirstName(rs.getString("first_name"));
        client.setLastName(rs.getString("last_name"));
        client.setEmail(rs.getString("email"));
        client.setPassword(rs.getString("password"));
        return client;
      });
    } catch (EmptyResultDataAccessException e) {
      return null;
    }
  }

}
