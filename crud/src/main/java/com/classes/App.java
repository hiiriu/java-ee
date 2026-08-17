/*CRUD
Criar uma classe chamada Personagem. Esta classe deve ter os seguintes campos (com getters, setters e construtores):
   	private String nome;
	private String especie;
	private String comidaFavorita;
 
 
Criar um endpoint (“/personagem”) que permita fazer operações CRUD:
	Usar o método POST para criar uma nova personagem.
	Usar o método GET para ler todas as personagens.
*/

package com.classes;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/personagem")

public class App {
        public class Personagem {

                private String nome;
                private String especie;
                private String comidaFavorita;

                public Personagem(String nome, String especie, String comidaFavorita) {
                        this.nome = nome;
                        this.especie = especie;
                        this.comidaFavorita = comidaFavorita;
                }

                // getters e setters
                public String getNome() {
                        return nome;
                }

                public void setNome(String nome) {
                        this.nome = nome;
                }

                public String getEspecie() {
                        return especie;
                }

                public void setEspecie(String especie) {
                        this.especie = especie;
                }

                public String getComidaFavorita() {
                        return comidaFavorita;
                }

                public void setComidaFavorita(String comidaFavorita) {
                        this.comidaFavorita = comidaFavorita;
                }
        }

        @GET
        public void personagem() {

                // construtores
                Personagem novoPersonagem = new Personagem("Olá", "Oi", "Papoi");

                novoPersonagem.setNome("Maria");
                novoPersonagem.setEspecie("Humana :)");
                novoPersonagem.setComidaFavorita("Quesadilla");

                System.out.println(novoPersonagem.getNome());
                System.out.println(novoPersonagem.getEspecie());
                System.out.println(novoPersonagem.getComidaFavorita());
                System.out.println(novoPersonagem);
                System.out.println(novoPersonagem.toString());

        }
}
