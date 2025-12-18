package com.example.clientapi.business;

import com.example.clientapi.entity.ClientEntity;
import com.example.clientapi.mapper.ClientMapper;
import com.example.clientapi.repository.ClientRepository;
import dto.clientapi.SignupRequest;
import dto.clientapi.SignupResponse;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

@Service
public class ClientBusiness {

  @Inject
  private ClientRepository clientRepository;

  public SignupResponse signup(SignupRequest signupRequest) {
    if (clientRepository.emailExists(signupRequest.getEmail())) {
      throw new WebApplicationException("Email already used", Response.Status.CONFLICT);
    }

    ClientEntity clientEntity = ClientMapper.toEntity(signupRequest);

    String hashedPassword = hashPassword(clientEntity.getPassword());
    clientEntity.setPassword(hashedPassword);

    ClientEntity savedClient = clientRepository.addClient(clientEntity);

    return ClientMapper.toSignupResponse(savedClient);
  }

  private String hashPassword(String password) {
    try {
      MessageDigest digest = MessageDigest.getInstance("SHA-256");
      byte[] hash = digest.digest(password.getBytes());
      return Base64.getEncoder().encodeToString(hash);
    } catch (NoSuchAlgorithmException e) {
      throw new RuntimeException("Error hashing password", e);
    }
  }

}
