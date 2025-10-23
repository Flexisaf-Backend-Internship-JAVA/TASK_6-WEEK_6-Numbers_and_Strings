public class ConversionAndStringManipulation {

    // Method to convert a number to a String
    public static String numberToString(int number) {
        return String.valueOf(number); // Converts int to String
    }

    // Method to convert a String back to a number
    public static int stringToNumber(String str) {
        return Integer.parseInt(str); // Converts String to int
    }

    // Method to reverse a String
    public static String reverseString(String input) {
        StringBuilder reversed = new StringBuilder(input);
        return reversed.reverse().toString(); // Uses StringBuilder for efficiency
    }

    // Demonstrate Math class and Character class
    public static void demonstrateMathAndCharacter() {
        double radius = 5.0;
        double area = Math.PI * Math.pow(radius, 2); // Using static Math methods
        System.out.println("Area of circle with radius 5: " + area);

        char c = 'a';
        if (Character.isLetter(c)) {
            System.out.println("'" + c + "' is a letter.");
        }
        System.out.println("Uppercase: " + Character.toUpperCase(c));
    }

    public static void main(String[] args) {
        // Converting numbers and strings
        int num = 12345;
        String numStr = numberToString(num);
        System.out.println("Number to String: " + numStr);

        int convertedBack = stringToNumber(numStr);
        System.out.println("String back to Number: " + convertedBack);

        // Reverse a string
        String text = "hello world";
        String reversed = reverseString(text);
        System.out.println("Original String: " + text);
        System.out.println("Reversed String: " + reversed);

        // Demonstrate Math and Character classes
        demonstrateMathAndCharacter();

        // Demonstrate Autoboxing and Unboxing
        Integer boxed = num;  // Autoboxing: int → Integer
        int unboxed = boxed;  // Unboxing: Integer → int
        System.out.println("Autoboxed Integer: " + boxed);
        System.out.println("Unboxed int: " + unboxed);
    }
}
