public class Main {
    public static void main(String[] args) {
        RateLimiter limiter = new RateLimiter(3);

        for (int i = 1; i <= 4; i++) {
            System.out.println("Request " + i + ": " + limiter.allowRequest());
        }
    }
}
