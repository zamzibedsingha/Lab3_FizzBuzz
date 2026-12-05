package Project;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class FizzBuzzComboTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void multipleOfThreeAndFiveReturnsFizzBuzz() {
        assertEquals("FizzBuzz", fb.convert(15));
        assertEquals("FizzBuzz", fb.convert(30));
        assertEquals("FizzBuzz", fb.convert(90));
    }
    
}
