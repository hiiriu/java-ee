/*4. Análise Forense
Se o vosso programa detetar um alien morto, deve iniciar uma investigação após o alerta para descobrir onde ele foi visto pela última vez.
Isolem o URL do episódio e façam o Java disparar um segundo pedido HTTP para o URL do episódio que acabaram de descobrir.
Extraiam o nome desse episódio e mostrem o veredicto no ecrã com este formato:
[ALERTA FORENSE] O último registo do alien morto foi no episódio: '...'.
*/

package com.ricknmorty;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class App {

    public static void main(String[] args) throws Exception {

        int vivos = 0;
        int mortos = 0;

        HttpClient client = HttpClient.newHttpClient();
        ObjectMapper mapper = new ObjectMapper();

        for (int i = 1; i <= 20; i++) {

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://rickandmortyapi.com/api/character/" + i))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            String body = response.body();

            try {
                JsonNode jsonNode = mapper.readTree(body);
                String status = jsonNode.get("status").asText();
                String species = jsonNode.get("species").asText();

                if (status.equals("Dead") && species.equals("Alien")) {
                    System.out.println("[Perigo] Um Alien foi encontrado morto com o ID " + i + "!");

                    JsonNode episodes = jsonNode.get("episode");
                    // List<String> episodes = mapper.convertValue(jsonNode.get("episode"), new
                    // TypeReference<List<String>>() {});

                    String ep = episodes.get(episodes.size() - 1).asText();

                    System.out.println("O URL do Episódio é:" + ep);

                    HttpRequest reqEp = HttpRequest.newBuilder()
                            .uri(URI.create(ep))
                            .GET()
                            .build();

                    HttpResponse<String> responseEp = client.send(reqEp, HttpResponse.BodyHandlers.ofString());
                    String body2 = responseEp.body();
                    JsonNode episodeNode = mapper.readTree(body2);

                    JsonNode nomeEp = episodeNode.get("name");
                    System.out.println("[ALERTA FORENSE] O último registo do alien morto foi no episódio:" + nomeEp);
                }

            } catch (Exception e) {
                System.out.println("Exception Genérica");

            }
        }
    }
}
