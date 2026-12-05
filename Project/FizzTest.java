package Project;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class FizzTest {
    FizzBuzz fizzBuzz = new FizzBuzz();

    @Test
    void shouldBeFizzFor3(){
        assertTrue(fizzBuzz.isFizz(3));
    }
}
