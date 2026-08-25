package com.classes;

import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class Service {

    @Inject
    Repository repository; // inicialização

    public List<personagem> getAll() {
        return repository.listarTodos();
    }

    public void registarPersonagens(personagem personagem) {

        if (personagem.getComidaFavorita() == null || personagem.getComidaFavorita().isBlank()) {
            personagem.setComidaFavorita("pizza");
        }

        repository.guardar(personagem);
    }

    public void apagarPersonagem(int id) {
        repository.apagar(id);
    }

    public void alterarPersonagem(int id, personagem personagem) {
        repository.alterar(id, personagem);
    }

    public personagem getPersonagem(int id) {
        return repository.buscar(id);

    }

}
