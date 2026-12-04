public class FizzBuzz {
    public String convert(int number) {
        if (isMultipleOf(number, 15)){
            return "FizzBuzz";
        }

        if (isMultipleOf(number, 3)) {
            return "Fizz";
        }
        if (isMultipleOf(number, 5)) {
            return "Buzz";
        }

        return String.valueOf(number);
    }

    private boolean isMultipleOf(int number, int divisor) {
        return number % divisor == 0;
    }

        public String[] generate() {
        return new String[0];
    }   
}