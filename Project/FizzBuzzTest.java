import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {
    @Test
    void oneReturnsOne() {
        assertEquals("1", new FizzBuzz().convert(1));
    }
}