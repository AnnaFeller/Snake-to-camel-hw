import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SnakeToCamelTest {

    @Test
    void convertSnakeToCamel() {
        assertEquals("snakeToCamel", SnakeToCamel.convert("snake_to_camel"));
        assertEquals("snakeToCamel", SnakeToCamel.convert("__snake___to_camel_"));
        assertEquals("snakeToCamel", SnakeToCamel.convert("snake___to_camel"));
        assertEquals("snakeToCamel", SnakeToCamel.convert("sNaKe____to_camel_"));
        assertEquals("snakeToCamel", SnakeToCamel.convert("___SNAKE___to___camel___"));
        assertEquals("word", SnakeToCamel.convert("WORd"));
        assertEquals("!@#$%", SnakeToCamel.convert("!@#$%"));
        assertEquals("asvFghIop", SnakeToCamel.convert("asv__ fgh_iop_"));
    }
}
