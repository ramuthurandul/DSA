public class RabbitProblem {

    public static long rabbitPairsAtMonth(int months) {
        if (months <= 0) {
            throw new IllegalArgumentException("Months must be positive");
        }
        if (months == 1 || months == 2) {
            return 1L;
        }

        long prevTwo = 1L; // F(n-2)
        long prevOne = 1L; // F(n-1)
        long current = 1L;

        for (int month = 3; month <= months; month++) {
            current = prevOne + prevTwo;
            prevTwo = prevOne;
            prevOne = current;
        }
        return current;
    }

    public static void main(String[] args) {
        int totalMonths = 12;
        for (int m = 1; m <= totalMonths; m++) {
            System.out.printf("Month %2d: %d rabbit pair(s)%n", m, rabbitPairsAtMonth(m));
        }
    }
}