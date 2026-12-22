import java.util.ArrayList;
import java.util.List;

public class RangePrimePrinter {
    public static void main(String[] args) {
        int start = 10;
        int end = 30;

        List<Integer> primes = new ArrayList<>();
        for (int num = start; num <= end; num++) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }

        System.out.printf("Primes (%d-%d): %s | Count: %d%n", start, end, primes, primes.size());
    }

    private static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        for (int divisor = 2; divisor * divisor <= num; divisor++) {
            if (num % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
