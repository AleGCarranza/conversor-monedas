import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/";
    private static final String API_KEY = "cb106f6eef00908c7cdfca8c";
    
    private HttpClient client;
    
    public ApiClient() {
        this.client = HttpClient.newHttpClient();
    }
    
    public double obtenerTasaCambio(String monedaOrigen, String monedaDestino) throws Exception {
        String url = API_URL + API_KEY + "/pair/" + monedaOrigen + "/" + monedaDestino;
        
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() == 200) {
            JsonObject jsonResponse = JsonParser.parseString(response.body()).getAsJsonObject();
            
            if (jsonResponse.get("result").getAsString().equals("success")) {
                return jsonResponse.get("conversion_rate").getAsDouble();
            } else {
                throw new Exception("Error en la respuesta de la API");
            }
        } else {
            throw new Exception("Error al conectar con la API");
        }
    }
}
