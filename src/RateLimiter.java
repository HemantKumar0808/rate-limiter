/**
 * Allows at most a configured number of requests in each clock second.
 */
public class RateLimiter {
    private final int limit;
    private long currentSecond;
    private int requestCount;

    public RateLimiter(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("Limit must be greater than zero");
        }

        this.limit = limit;
        this.currentSecond = System.currentTimeMillis() / 1000;
        this.requestCount = 0;
    }

    /**
     * Returns true if this request fits within the limit for the current second.
     */
    public synchronized boolean allowRequest() {
        long second = System.currentTimeMillis() / 1000;

        if (second != currentSecond) {
            currentSecond = second;
            requestCount = 0;
        }

        if (requestCount >= limit) {
            return false;
        }

        requestCount++;
        return true;
    }
}
