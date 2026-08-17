/*
CSR
Reestruturem o vosso código para respeitar o padrão de desenho Controller-Service-Repository.
- Controller só deve ser responsável por receber os pedidos HTTP e reencaminhar para o Service.
- Repository só deve ter código relacionado com a persistência de dados.
- Service deve estabelecer a comunicação entre os outros componentes e qualquer lógica de processamento que seja necessária.
Para o Service ter alguma lógica pela qual é responsável, façam com que qualquer criação de personagem que não inclua a "comidaFavorita" atribua automaticamente um valor a esse campo (uma comida ao vosso critério). 
 */
package com.classes;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class Service {

    @Inject
    private Repository repository; //inicialização

    public List<personagem> getAll(){
        return repository.listarTodos();
    }

    public String registarPersonagens(personagem personagem){

        if (personagem.getComidaFavorita() == null || personagem.getComidaFavorita().isBlank()) {
            personagem.setComidaFavorita("pizza");

        }
        return null;

    }

}
