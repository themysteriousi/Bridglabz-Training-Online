public class ArmStrong {
    public static void main(String[] args) {

        int[] numbers = {153, 240, 370, 1634, 54748, 12345};

        for (int num : numbers) {
            int digits = String.valueOf(num).length();
            int temp = num;
            int sum = 0;

            while (temp > 0) {
                int digit = temp % 10;
                sum = sum + (int) Math.pow(digit, digits);
                temp = temp / 10;
            }

            if (sum == num) {
                System.out.println(num + " Special Match");
            } else {
                System.out.println(num + " Regular");
            }
        }
    }
}