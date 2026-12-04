import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FizzBuzzTest {
    @Test
    void oneReturnsOne() {
        assertEquals("1", new FizzBuzz().convert(1));
    }

    @Test
    void multiplesOfThreeReturnFizz() {
        assertEquals("Fizz", new FizzBuzz().convert(3));
        assertEquals("Fizz", new FizzBuzz().convert(6));
        assertEquals("Fizz", new FizzBuzz().convert(99));
    }

    @Test
    void multiplesOfFiveReturnBuzz() {
        assertEquals("Buzz", new FizzBuzz().convert(5));
        assertEquals("Buzz", new FizzBuzz().convert(10));
        assertEquals("Buzz", new FizzBuzz().convert(100));
    }

        @Test
    void multiplesOfFifteenReturnFizzBuzz() {
        assertEquals("FizzBuzz", new FizzBuzz().convert(15));
        assertEquals("FizzBuzz", new FizzBuzz().convert(30));
        assertEquals("FizzBuzz", new FizzBuzz().convert(90));
    }

        @Test
    void generatesOneToHundred() {
        String[] result = new FizzBuzz().generate();
        assertEquals(100, result.length);
        assertEquals("1", result[0]);
        assertEquals("2", result[1]);
        assertEquals("Fizz", result[2]);
        assertEquals("Buzz", result[4]);
        assertEquals("FizzBuzz", result[14]);
        assertEquals("98", result[97]);
        assertEquals("Fizz", result[98]);
        assertEquals("Buzz", result[99]);
    }
}