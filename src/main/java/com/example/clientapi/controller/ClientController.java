package com.example.clientapi.controller;

import com.example.clientapi.business.ClientBusiness;
import dto.clientapi.SigninRequest;
import dto.clientapi.SigninResponse;
import dto.clientapi.SignupRequest;
import dto.clientapi.SignupResponse;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.stereotype.Controller;

@Controller
@Path("/auth")
public class ClientController {

  private final ClientBusiness clientBusiness;

  public ClientController(ClientBusiness clientBusiness) {
    this.clientBusiness = clientBusiness;
  }

  @POST
  @Path("/signup")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response signup(SignupRequest signupRequest) {
    SignupResponse response = clientBusiness.signup(signupRequest);
    return Response.status(Response.Status.CREATED).entity(response).build();
  }

  @POST
  @Path("/signin")
  @Consumes(MediaType.APPLICATION_JSON)
  @Produces(MediaType.APPLICATION_JSON)
  public Response signin(SigninRequest signinRequest) {
    SigninResponse response = clientBusiness.signin(signinRequest);
    return Response.status(Response.Status.OK).entity(response).build();
  }
}
