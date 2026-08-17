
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
  

CRUD

Criar uma classe chamada Personagem. Esta classe deve ter os seguintes campos (com getters, setters e construtores):
   	private String nome;
	private String especie;
	private String comidaFavorita;
 
 
Criar um endpoint (“/personagem”) que permita fazer operações CRUD:
	Usar o método POST para criar uma nova personagem.
	Usar o método GET para ler todas as personagens.
*/

package com.ricknmorty;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@jakarta.ws.rs.Path("/census")
public class App {

    @GET
    public Response doGet(
            @QueryParam("showAlerts") String showAlertsParam,
            @QueryParam("offset") String offsetParam,
            @QueryParam("limit") String limitParam) throws Exception {

        HttpClient client = HttpClient.newHttpClient();
        ObjectMapper mapper = new ObjectMapper();

        if (showAlertsParam != null && !showAlertsParam.equals("true") && !showAlertsParam.equals("false")) {
            return Response.status(400)
                    .entity("{\"status\": 400, \"error\": \"Bad Request\", \"message\": \"O parâmetro 'showAlerts' deve ser 'true' ou 'false'.\"}")
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }

        boolean showAlerts = (showAlertsParam != null) ? Boolean.parseBoolean(showAlertsParam) : true;

        int vivos = 0;
        int mortos = 0;

        int offset;
        int limit;

        // String jsonString = "{\"status\":\"400\",\"error\":\"Bad
        // Request\",\"message\":\"O parâmetro 'limit' deve ser um número inteiro entre
        // 1 e 50.\"}";

        // verificar que os números são inteiros
        try {
            offset = (offsetParam != null) ? Integer.parseInt(offsetParam) : 1;
            limit = (limitParam != null) ? Integer.parseInt(limitParam) : 20;
        } catch (NumberFormatException e) {
            return Response.status(400)
                    .entity("{\"status\": 400, \"error\": \"Bad Request\", \"message\": \"Os parâmetros 'offset' e 'limit' devem ser números inteiros.\"}")
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }

        // verificar que o limite é válido
        if (limit < 0 || limit > 50) {
            return Response.status(400)
                    .entity("{\"status\": 400, \"error\": \"Bad Request\", \"message\": \"O parâmetro 'limit' deve ser um número inteiro entre 0 e 50.\"}")
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }

        StringBuilder html = new StringBuilder();

        try {
            for (int i = offset; i < offset + limit; i++) {
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("https://rickandmortyapi.com/api/character/" + i))
                        .GET()
                        .build();

                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() != 200) {
                    continue;
                }

                JsonNode jsonNode = mapper.readTree(response.body());
                String status = jsonNode.get("status").asText();
                String species = jsonNode.get("species").asText();
                // String url = jsonNode.get("episode").get(0).asText();

                JsonNode url = jsonNode.get("episode");
                String ep = url.get(url.size() - 1).asText();

                if (status.equals("Dead")) {
                    mortos++;

                    if (species.equals("Alien")) {
                        html.append("[Perigo] Um Alien foi encontrado morto com o ID ")
                                .append(i).append(".<br>");

                        // JsonNode episodes = jsonNode.get("episode");
                        HttpRequest requestName = HttpRequest.newBuilder()
                                .uri(URI.create(ep))
                                .GET()
                                .build();

                        HttpResponse<String> responseName = client.send(requestName,
                                HttpResponse.BodyHandlers.ofString());

                        if (responseName.statusCode() != 200) {
                            continue;
                        }

                        JsonNode jsonNode2 = mapper.readTree(responseName.body());
                        String name = jsonNode2.get("name").asText();
                        if (showAlerts) {
                            html.append("[ALERTA FORENSE] O ultimo registo do alien morto foi no episodio: ")
                                    .append(name).append(".<br>");
                        }
                    }

                } else if (status.equals("Alive")) {
                    vivos++;
                }
            }

            html.append("Vivos: ").append(vivos).append("<br>");
            html.append("Mortos: ").append(mortos).append("<br>");

            String timestamp = LocalDateTime.now().toString();
            String logLine = "[" + timestamp + "] Servlet /test executado com sucesso." + System.lineSeparator();
            Files.writeString(Path.of("citadela_audit.log"), logLine,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new WebApplicationException("Pedido interrompido", e);
        }

        return Response.ok(html.toString()).type(MediaType.TEXT_HTML).build();
    }
}
