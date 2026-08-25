package com.classes;

import java.util.List;
import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/personagem")
public class Controller {

    @Inject
    private Service service;

    @POST
    public String personagem(personagem personagem) {
        service.registarPersonagens(personagem);
        return "Personagem Criada!";
    }

    @GET
    public List<personagem> getPersonagens() {
        return service.getAll();
    }

    @Path("/{id}")
    @GET
    public personagem getPersonagem(@PathParam("id") int id){
        return service.getPersonagem(id);
    }

    @Path("/{id}")
    @DELETE
    public String apagarPersonagem(@PathParam("id") int id){
        service.apagarPersonagem(id);
        return "Personagem Apagada!";
    }

    @Path("/{id}")
    @PUT
    public String alterarPersonagem(@PathParam("id") int id, personagem personagem){
        service.alterarPersonagem(id, personagem);
        return "Personagem Alterada!";
    }

}
