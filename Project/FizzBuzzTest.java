package Project;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class FizzBuzzTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void ordinaryNumberReturnsItself() {
        assertEquals("1", fb.convert(1));
        assertEquals("2", fb.convert(2));
        assertEquals("4", fb.convert(4));
    }

    @Test
    void convertReturnsFizzForMultipleOfThree() {
        assertEquals("Fizz", fb.convert(3));
        assertEquals("Fizz", fb.convert(99));
    }

    @Test
    void convertReturnsBuzzForMultipleOfFive() {
        assertEquals("Buzz", fb.convert(5));
        assertEquals("Buzz", fb.convert(100));
    }
}
