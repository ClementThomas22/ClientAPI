package com.example.clientapi.controller;

import com.example.clientapi.business.ClientBusiness;
import dto.clientapi.SignupRequest;
import dto.clientapi.SignupResponse;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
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

}
