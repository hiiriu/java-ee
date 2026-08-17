package com.example;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.*; //buscar tudo dentro do jakarta - má prática pq nao precisamos de tudo
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

/*
@WebServlet("/test")
public class App extends HttpServlet {

    @Override 
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    //super.doGet(req,resp);
        resp.getWriter().write("----------------");
        resp.getWriter().write("Servlet Online!");
        resp.getWriter().write("----------------");
    }
}
*/

@Path("/test")

public class App {

    public class Animal {
        private int nPatas;
        private String nome;

        private getnPatas(int patas){
            this.patas = patas;
        }

        private getNome(String nome){
            this.nome = nome;
        }

    }

    @GET
    // @Produces(MediaType.APPLICATION_JSON)
    public void ping() { // devolve o que quisermos, Response é a mais correta
        // buscar o parametro e parse automatioc
        System.out.println("Olá!");
        // return "ID: " + id + "; user: " + user;

        // String string = "123";
        // String string2 = "123";

        Animal novoAnimal = new Animal(2, "passaro");
       
        novoAnimal.setnPatas(4);

        System.out.println(novoAnimal.getNome());
        System.out.println(novoAnimal.getnPatas());
        System.out.println(novoAnimal);
        System.out.println(novoAnimal.toString());

    }
}

/*
 * public static void main( String[] args ) throws Exception {
 * String jsonString = "{\"id\":\"1\",\"nome\":\"Rodrigo\"}";
 * 
 * ObjectMapper mapper = new ObjectMapper();
 * 
 * try { //tenta correr o codigo
 * 
 * JsonNode jsonNode = mapper.readTree(jsonString);
 * 
 * int id = jsonNode.get("id").asInt();//transformar json num inteiro
 * String nome = jsonNode.get("nome").asText();//transformar json num texto
 * 
 * System.out.println( "id:" + id);
 * System.out.println( "nome: " + nome);
 * 
 * }//exceção da mais especifica à mais genérica
 * /* catch(JsonMappingException me){ // se não correr correr este codigo
 * System.out.println( "Erro a mapear a String Json" );
 * }
 * catch(JsonProcessingException pe){ // se não correr correr este codigo
 * System.out.println( "Erro a processar a String Json" );
 * }
 * catch (Exception e){
 * System.out.println( "Exception Genérica");
 * }
 * 
 * 
 * 
 * System.out.println( "Hello World!" );
 * 
 * }
 */
