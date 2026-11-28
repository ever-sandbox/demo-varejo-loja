package acme.loja.catalogo.importador;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Instant;
import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void eventoSegueOSchemaV1() {
        String json = App.evento("DEMO-001", "Caneca de exemplo", 2990, Instant.parse("2026-01-01T00:00:00Z"));
        assertEquals(
            "{\"sku\":\"DEMO-001\",\"nome\":\"Caneca de exemplo\",\"precoCentavos\":2990,"
                + "\"importadoEm\":\"2026-01-01T00:00:00Z\"}",
            json);
        assertEquals("loja.catalogo.produto.importado.v1", App.TOPICO);
    }
}
