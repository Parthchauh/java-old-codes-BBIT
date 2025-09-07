class PrimeNumbers {
    public static void main (String[] args) {
        int start = 10;
        int end = 100;

        for (int i = start; i <= end; i++) {
            boolean isPrime = true;

            // Check if i is divisible by any number other than 1 and itself
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            // If not divisible by any number other than 1 and itself, it's prime
            if (isPrime && i > 1) {
                System.out.print(" " + i);
            }
        }
    }
}
