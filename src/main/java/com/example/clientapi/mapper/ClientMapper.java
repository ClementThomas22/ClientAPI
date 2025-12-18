package com.example.clientapi.mapper;

import com.example.clientapi.entity.ClientEntity;
import dto.clientapi.SignupRequest;
import dto.clientapi.SignupResponse;

public class ClientMapper {

  public static ClientEntity toEntity(final SignupRequest request) {
    ClientEntity entity = new ClientEntity();
    entity.setFirstName(request.getFirstName());
    entity.setLastName(request.getLastName());
    entity.setEmail(request.getEmail());
    entity.setPassword(request.getPassword());
    return entity;
  }

  public static SignupResponse toSignupResponse(final ClientEntity entity) {
    SignupResponse response = new SignupResponse();
    response.setId(Long.valueOf(entity.getId()));
    response.setEmail(entity.getEmail());
    return response;
  }

}
