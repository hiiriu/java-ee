package com.classes;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Repository {

    private List<personagem> lista = new ArrayList<>();

    public void guardar(personagem personagem) {
        lista.add(personagem);
    }

    public List<personagem> listarTodos() {
        return lista;
    }

}
