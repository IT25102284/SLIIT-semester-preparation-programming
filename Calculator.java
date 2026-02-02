public class Calculator {

    public static void main(String[] args) {

        // (3 ∗4+5∗7)^2
        System.out.println(square(add(multiply(3, 4), multiply(5, 7))));

        // (4 +7)^2 +(8+3)^2
        System.out.println(add(square(add(4, 7)), square(add(8, 3))));
    }

    //add method
    private static int add(final int a, final int b) {
        return a + b;
    }

    //mul method
    private static int multiply(final int a, final int b) {
        return a * b;
    }

    //square method
    private static int square(final int a) {
        return (int) Math.pow(a, 2);
    }

}
