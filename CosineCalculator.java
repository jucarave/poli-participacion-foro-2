import java.util.Scanner;

public class CosineCalculator {

    /**
     * Absolute value function.
     * @param value real number
     * @return absolute value
     */
    public static double absolute(double value) {
        return (value < 0) ? -value : value;
    }

    /**
     * Computes cosine using Taylor series with tolerance.
     * cos(x) = 1 - x^2/2! + x^4/4! - ...
     *
     * @param x angle in radians
     * @param tolerance minimum significant value for each term
     * @return approximated cosine value
     */
    public static double cosineTaylor(double x, double tolerance) {
        double result = 1.0; // first term of the series
        double term = 1.0; // current term in the series
        int n = 1; // term index
        int maxIterations = 100000; // safety limit to prevent infinite loops

        while (n <= maxIterations) {
            term *= (-x * x) / ((2.0 * n - 1.0) * (2.0 * n)); // calculate the next term in the series using the previous term
            if (absolute(term) < tolerance) { // if the term is smaller than the tolerance, we can stop
                break;
            }
            // Add the current term to the result
            result += term;
            n++;
        }

        return result;
    }

    /**
     * Entry point of the program.
     * Reads an angle in radians and prints its cosine approximation.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double angle = scanner.nextDouble();
        scanner.close();

        double tolerance = 0.0000000001;
        double approximation = cosineTaylor(angle, tolerance);

        System.out.println(approximation);
    }
}