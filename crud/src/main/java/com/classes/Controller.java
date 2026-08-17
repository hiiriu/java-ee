package com.classes;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("/personagem")
public class Controller {

    @Inject
    private Service service;

    @GET
    public List<personagem> getPersonagens() {
        return service.getAll();
    }

    @POST
    public String personagem(personagem personagem) {
        service.registarPersonagens(personagem);
        return "Personagem Criada!";
    }

}
