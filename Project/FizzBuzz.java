package Project;

public class FizzBuzz {

    public String convert(int number) {
        return String.valueOf(number);
    }

    public boolean isFizz(int number) {
        return number % 3 == 0;
    }

    public boolean isBuzz(int number) {
        return number % 5 == 0;
    }
}