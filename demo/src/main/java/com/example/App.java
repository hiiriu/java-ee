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

@WebServlet("/")
public class App extends HttpServlet {

    @Override 
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       // super.doGet(req,resp);
        resp.getWriter().write("----------------");
        resp.getWriter().write("Servlet Online!");
        resp.getWriter().write("----------------");
    }
}  

/*public static void main( String[] args ) throws Exception {
        String jsonString = "{\"id\":\"1\",\"nome\":\"Rodrigo\"}";

        ObjectMapper mapper = new  ObjectMapper();
       
        try { //tenta correr o codigo

            JsonNode jsonNode = mapper.readTree(jsonString);

            int id = jsonNode.get("id").asInt();//transformar json num inteiro
            String nome = jsonNode.get("nome").asText();//transformar json num texto
           
            System.out.println( "id:" + id);
            System.out.println( "nome: " + nome);

        }//exceção da mais especifica à mais genérica
       /*  catch(JsonMappingException me){  // se não correr correr este codigo
            System.out.println( "Erro a mapear a String Json" );
        }
        catch(JsonProcessingException pe){  // se não correr correr este codigo
             System.out.println( "Erro a processar a String Json" );
        }
        catch (Exception e){
             System.out.println( "Exception Genérica");
        }

       

        System.out.println( "Hello World!" );

    }*/

