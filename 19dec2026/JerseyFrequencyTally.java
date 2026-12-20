public class JerseyFrequencyTally {
    public static void main(String[] args) {
        int[] jerseyTags = {3, 1, 3, 2, 1, 3, 4};
        boolean[] counted = new boolean[jerseyTags.length];

        for (int i = 0; i < jerseyTags.length; i++) {
            if (counted[i]) {
                continue;
            }

            int tag = jerseyTags[i];
            int count = 0;
            for (int j = i; j < jerseyTags.length; j++) {
                if (jerseyTags[j] == tag) {
                    counted[j] = true;
                    count++;
                }
            }

            System.out.printf("%d -> %d player(s)%n", tag, count);
        }
    }
}
