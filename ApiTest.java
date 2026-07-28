import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiTest {
    public static void main(String[] args) throws Exception{
        // fazer os pedidos a uma classe
        HttpClient client = HttpClient.newHttpClient();

        // request classe - builder url e método
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://rickandmortyapi.com/api/character/16"))
        .GET()
        .build();

        // guardar resposta
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


        System.out.println(response.body());
        //System.out.println(response.statusCode());
        //System.out.println(response.uri());
    }
}
