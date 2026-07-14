/**
 * Provides basic integer arithmetic operations.
 * <p>
 * Includes integer division, average calculation, and a sample
 * {@code main} method for demonstration.
 */
public class Calculator {

    /**
     * Divides one integer by another using integer division.
     *
     * @param dividend the number to be divided
     * @param divisor  the number to divide by
     * @return the integer quotient of {@code dividend / divisor}
     */
    public static int divide(int dividend, int divisor) {
        return dividend / divisor;
    }

    /**
     * Calculates the integer average of the given numbers.
     *
     * @param numbers the array of values to average
     * @return the integer average, computed as the sum divided by array length
     */
    public static int calculateAverage(int[] numbers) {
        int totalSum = calculateSum(numbers);
        return totalSum / numbers.length;
    }

    /**
     * Calculates the sum of all values in the given array.
     *
     * @param numbers the array of values to sum
     * @return the total sum of all elements
     */
    private static int calculateSum(int[] numbers) {
        int totalSum = 0;

        for (int index = 0; index < numbers.length; index++) {
            totalSum += numbers[index];
        }

        return totalSum;
    }

    /**
     * Application entry point. Runs a sample average calculation
     * and prints the result to standard output.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        int[] sampleNumbers = {10, 20, 30};

        System.out.println("Average = " + calculateAverage(sampleNumbers));
    }
}
