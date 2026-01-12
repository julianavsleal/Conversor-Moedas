import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;



public class Consulta {

    String apiKey = System.getenv("API_KEY");

    public double converterMoeda(String origem, String destino, double valor) throws Exception {
        String urlStr = "https://v6.exchangerate-api.com/v6/" + apiKey +
                "/pair/" + origem + "/" + destino + "/" + valor;

        // Cria o objeto URIUSD
        URI endereco = URI.create(urlStr);

        // Cria a requisição
        HttpRequest request = HttpRequest.newBuilder()
                .uri(endereco)
                .build();

        // Envia a requisição e recebe a resposta
        HttpResponse<String> response = HttpClient
                .newHttpClient()
                .send(request, HttpResponse.BodyHandlers.ofString());

        // Conversão para JSON usando Gson
        JsonElement elemento = JsonParser.parseString(response.body());
        JsonObject objectRoot = elemento.getAsJsonObject();

        // Accessando o JsonObject
        double taxa = objectRoot.get("conversion_rate").getAsDouble();
        double convertido = objectRoot.get("conversion_result").getAsDouble();

        System.out.println("Taxa usada: " + taxa);

        return convertido;


    }
}