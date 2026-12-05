package Project;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BuzzTest {
    FizzBuzz fb = new FizzBuzz();

    @Test
    void multiplesOf5AreBuzz(){
        assertTrue(fb.isBuzz(5));
        assertTrue(fb.isBuzz(10));
        assertTrue(fb.isBuzz(15));
    }

    @Test 
    void nonMultiplesOf5AreNotBuzz(){
        assertFalse(fb.isBuzz(1));
        assertFalse(fb.isBuzz(3));
        assertFalse(fb.isBuzz(7));
    }

}
