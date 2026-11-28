package acme.loja.catalogo.api;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;

/** catalogo-api: contrato em api/v1/openapi.yaml. */
public final class App {
    record Produto(String id, String sku, String nome, long precoCentavos) {
        String json() {
            return "{\"id\":\"%s\",\"sku\":\"%s\",\"nome\":\"%s\",\"precoCentavos\":%d}"
                .formatted(id, sku, nome, precoCentavos);
        }
    }

    static final List<Produto> PRODUTOS = List.of(
        new Produto("00000000-0000-0000-0000-000000000001", "DEMO-001", "Caneca de exemplo", 2990),
        new Produto("00000000-0000-0000-0000-000000000002", "DEMO-002", "Camiseta de exemplo", 5990));

    private App() {}

    static String produtosJson() {
        return "[" + String.join(",", PRODUTOS.stream().map(Produto::json).toList()) + "]";
    }

    public static HttpServer server(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/health", ex -> send(ex, "{\"status\":\"ok\"}"));
        server.createContext("/v1/produtos", ex -> send(ex, produtosJson()));
        return server;
    }

    private static void send(HttpExchange ex, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().add("Content-Type", "application/json");
        ex.sendResponseHeaders(200, bytes.length);
        try (OutputStream out = ex.getResponseBody()) {
            out.write(bytes);
        }
    }

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = server(port);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> server.stop(5)));
        server.start();
    }
}
