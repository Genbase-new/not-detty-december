public class Fibonacci {
    public static void main(String[] args) {

        int previous = 0;
        int beforePrevious = 1;

        while (beforePrevious <= 100) {

            System.out.println(beforePrevious);

            int fibonacci = previous + beforePrevious;

            previous = beforePrevious;
            beforePrevious = fibonacci;
        }
    }
}
