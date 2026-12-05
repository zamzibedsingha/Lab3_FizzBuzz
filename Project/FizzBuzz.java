
package Project;

public class FizzBuzz {

    public String convert(int number) {
        if (number % 3 ==0 && number % 5 ==0){
            return "FizzBuzz";
        }
        return String.valueOf(number);
    }

    public boolean isFizz(int number) {
        return number % 3 == 0;
    }

    public boolean isBuzz(int number) {
        return number % 5 == 0;
    }
}