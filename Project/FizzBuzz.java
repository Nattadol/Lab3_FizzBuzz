public class FizzBuzz {
    public String convert(int number) {
        if (isMultipleOf(number, 3)) {
            return "Fizz";
        }
        if (number % 5 == 0) {
            return "Buzz";
        }

        return String.valueOf(number);
    }

    private boolean isMultipleOf(int number, int divisor) {
        return number % divisor == 0;
    }

}