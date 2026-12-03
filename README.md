# Eshopbox Rate Limiter

A small Java rate limiter that allows up to a configurable number of requests per clock second.

## Run

```sh
javac src/RateLimiter.java src/Main.java
java -cp src Main
```

The example creates a limiter with a limit of three requests and prints the result of four calls.

## Thread safety

`allowRequest()` is synchronized, so only one thread can check and update the request count at a time. When the clock moves to a new second, the count resets. This prevents concurrent calls from allowing more than the configured limit in that second.

This uses a fixed clock-second window. Requests just before and just after a second changes belong to different windows, so it does not enforce a rolling limit over every possible 1,000 ms period.

## Design note

The limit must be greater than zero. I used Java's system clock to keep the implementation small; a production version could inject a clock to make time-based behavior easier to test.
