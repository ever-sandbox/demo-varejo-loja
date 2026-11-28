package acme.catalogo.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void sumsValues() {
        assertEquals(6, App.total(1, 2, 3));
        assertEquals(0, App.total());
    }
}
