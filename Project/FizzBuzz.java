package Project;

public class FizzBuzz {

    public String convert(int number) {
        return String.valueOf(number);
    }

    public boolean isFizz(int number) {
        return false;
    }

    public boolean isBuzz(int number) {
        return number % 5 == 0;
    }
}