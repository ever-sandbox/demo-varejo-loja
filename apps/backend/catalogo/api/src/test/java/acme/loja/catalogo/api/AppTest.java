package acme.loja.catalogo.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void produtosSeguemOContrato() {
        String json = App.produtosJson();
        assertTrue(json.startsWith("[{\"id\":"));
        assertTrue(json.contains("\"precoCentavos\":2990"));
    }

    @Test
    void healthResponde() throws Exception {
        var server = App.server(0);
        server.start();
        try {
            int port = server.getAddress().getPort();
            var resp = HttpClient.newHttpClient().send(
                HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/health")).build(),
                HttpResponse.BodyHandlers.ofString());
            assertEquals(200, resp.statusCode());
            assertEquals("{\"status\":\"ok\"}", resp.body());
        } finally {
            server.stop(0);
        }
    }
}
