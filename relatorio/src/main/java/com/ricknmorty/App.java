/*4. Análise Forense
Se o vosso programa detetar um alien morto, deve iniciar uma investigação após o alerta para descobrir onde ele foi visto pela última vez.
Isolem o URL do episódio e façam o Java disparar um segundo pedido HTTP para o URL do episódio que acabaram de descobrir.
Extraiam o nome desse episódio e mostrem o veredicto no ecrã com este formato:
[ALERTA FORENSE] O último registo do alien morto foi no episódio: '...'.
*/

/*
A - Servlet do Censo 
 
Criar uma servlet que disponibiliza o relatório através do caminho “/census” (contagem de vivos/mortos, alerta de alien morto e análise forense do episódio relativo ao perigo biológico).
 
Devolver o relatório em HTML em vez de escrever na consola.
 
Permitir que o pedido ao servlet defina o intervalo de personagens que devem ser analisados. (?offset=x&limit=y, x=1 e y=20 por defeito)
 
Permitir que o pedido defina se o alerta de ameaça biológica alienígena deve ou não ser gerado. (?showAlerts=true/false, true por defeito)
 
 
B - Validação de parâmetros e erros HTTP
 
Nem todos os pedidos do utilizador vão chegar corretos.
Regras de Validação:
O parâmetro limit não pode ser negativo nem superior a 50.
Os parâmetros offset e limit não podem ser texto.
O parâmetro showAlerts só pode ser true ou false.
Ação: Em caso de erro de validação, o Servlet deve:
Definir o código de estado HTTP para 400 Bad Request.
Retornar um JSON de erro estruturado, por exemplo:
{
  "status": 400,
  "error": "Bad Request",
  "message": "O parâmetro 'limit' deve ser um número inteiro entre 1 e 50."
}
 
 
	C - Desafios Extra
Criar um ficheiro HTML com um formulário para receber os parâmetros offset, limit e showAlerts.
Criar uma pasta no cliente HTTP Bruno para guardar todos os testes de validação.
  */

package com.ricknmorty;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@WebServlet("/census")
public class App extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        int vivos = 0;
        int mortos = 0;

        int offset = 1;
        int limit = 20;

        String jsonString = "{\"status\":\"400\",\"error\":\"Bad Request\",\"message\":\"O parâmetro 'limit' deve ser um número inteiro entre 1 e 50.\"}";
        boolean showAlert = req.getParameter("showAlert") == null ? true
                : Boolean.parseBoolean(req.getParameter("showAlert"));
        // boolean alerta = true;
        String offsetParam = req.getParameter("offset");
        String limitParam = req.getParameter("limit");

        if (offsetParam != null) {
            try {
                offset = Integer.parseInt(offsetParam);
                limit = Integer.parseInt(limitParam);

            } catch (NumberFormatException e) {
                // Here catch NumberFormatException
                // So input is not a int.
                resp.getWriter().write("input is not an int value" + "\n");
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("400 Bad Request" + "\n");
                return;
            }
        }

        if (limit < 0 || limit > 50) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("400 Bad Request");
            resp.getWriter().write(jsonString);
            return;
        }

        /*
         * if(parametro != null){
         * alerta = Boolean.parseBoolean("parametro");
         * }
         */

        // B
        HttpClient client = HttpClient.newHttpClient();
        ObjectMapper mapper = new ObjectMapper();

        try {
            for (int i = offset; i <= limit; i++) {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("https://rickandmortyapi.com/api/character/" + i))
                        .GET()
                        .build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
                String body = response.body();

                JsonNode jsonNode = mapper.readTree(body);
                String status = jsonNode.get("status").asText();
                String species = jsonNode.get("species").asText();

                if (status.equals("Alive")) {
                    vivos++;
                } else if (status.equals("Dead")) {
                    mortos++;
                }

                if (status.equals("Dead") && species.equals("Alien")) {
                    resp.getWriter().write("[Perigo] Um Alien foi encontrado morto com o ID " + i + "! \n");

                    JsonNode episodes = jsonNode.get("episode");
                    // List<String> episodes = mapper.convertValue(jsonNode.get("episode"), new
                    // TypeReference<List<String>>() {});

                    String ep = episodes.get(episodes.size() - 1).asText();
                    resp.getWriter().write("O URL do Episódio é:" + ep + " \n");

                    HttpRequest reqEp = HttpRequest.newBuilder()
                            .uri(URI.create(ep))
                            .GET()
                            .build();

                    HttpResponse<String> responseEp = client.send(reqEp, HttpResponse.BodyHandlers.ofString());
                    String body2 = responseEp.body();
                    JsonNode episodeNode = mapper.readTree(body2);

                    if (showAlert == true) {
                        JsonNode nomeEp = episodeNode.get("name");
                        resp.getWriter().write("[ALERTA FORENSE] O último registo do alien morto foi no episódio:" + nomeEp + "\n");
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        resp.getWriter().write("Vivos:" + vivos + "\n");
        resp.getWriter().write("Mortos:" + mortos);
    }
}