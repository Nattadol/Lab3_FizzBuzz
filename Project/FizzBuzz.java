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

    private static final int MAX_NUMBER = 100;

    public String[] generate() {
    String[] result = new String[MAX_NUMBER];

    for (int index = 0; index < result.length; index++) {
        result[index] = convert(index + 1);
    }

    return result;
}

    public static void main(String[] args) {
        FizzBuzz fizzBuzz = new FizzBuzz();

        for (String value : fizzBuzz.generate()) {
            System.out.println(value);
        }
    }
}