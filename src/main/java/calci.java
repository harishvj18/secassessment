public class calci {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    // ---- New in this version (Step 1: modified code) ----

    public int modulus(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot calculate modulus with zero");
        }
        return a % b;
    }

    public double power(double base, int exponent) {
        return Math.pow(base, exponent);
    }

    public double squareRoot(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("Cannot take square root of a negative number");
        }
        return Math.sqrt(value);
    }
}
