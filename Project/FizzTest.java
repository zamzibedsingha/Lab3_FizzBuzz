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

    @Test
    void shouldBeFizzFor6() {
        assertTrue(fizzBuzz.isFizz(6));
    }

    @Test
    void shouldBeFizzFor9() {
        assertTrue(fizzBuzz.isFizz(9));
    }

    @Test
    void shouldNotBeFizzFor4() {
        assertFalse(fizzBuzz.isFizz(4));
    }

    @Test
    void shouldNotBeFizzFor5() {
        assertFalse(fizzBuzz.isFizz(5));
    }
}
