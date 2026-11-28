package acme.loja.catalogo.importador;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Instant;

/** catalogo-importador: publica loja.catalogo.produto.importado.v1 (context/messaging/kafka). */
public final class App {
    static final String TOPICO = "loja.catalogo.produto.importado.v1";

    private App() {}

    /** Evento no formato de produto-importado.v1.schema.json. */
    static String evento(String sku, String nome, long precoCentavos, Instant importadoEm) {
        return "{\"sku\":\"%s\",\"nome\":\"%s\",\"precoCentavos\":%d,\"importadoEm\":\"%s\"}"
            .formatted(sku, nome, precoCentavos, importadoEm);
    }

    public static HttpServer server(int port) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/health", ex -> {
            byte[] bytes = "{\"status\":\"ok\"}".getBytes(StandardCharsets.UTF_8);
            ex.sendResponseHeaders(200, bytes.length);
            try (OutputStream out = ex.getResponseBody()) {
                out.write(bytes);
            }
        });
        return server;
    }

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server = server(port);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> server.stop(5)));
        server.start();
    }
}
