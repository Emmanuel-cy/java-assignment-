package com.emmanuel;


        public class TokenBucket {
            static void main() {

            }
            private final int maxCapacity;
            private int currentTokens;
            private int acceptedCount = 0;
            private int deniedCount = 0;

            public TokenBucket(int maxCapacity) {
                if (maxCapacity <= 0) {
                    throw new IllegalArgumentException("Capacity must be greater than zero.");
                }
                this.maxCapacity = maxCapacity;
                this.currentTokens = maxCapacity;
            }

            public boolean tryConsume(int tokensRequested) {
                if (tokensRequested <= 0) {
                    throw new IllegalArgumentException("Requested tokens must be positive.");
                }

                if (currentTokens < tokensRequested) {
                    deniedCount++;
                    return false;
                }

                currentTokens -= tokensRequested;
                acceptedCount++;
                return true;
            }

            public void refill(int tokensToAdd) {
                if (tokensToAdd <= 0) {
                    throw new IllegalArgumentException("Refill amount must be positive.");
                }

                currentTokens += tokensToAdd;
                if (currentTokens > maxCapacity) {
                    currentTokens = maxCapacity;
                }
            }

            public int getCapacity() {
                return maxCapacity;
            }

            public int getTokens() {
                return currentTokens;
            }

            public int getAllowed() {
                return acceptedCount;
            }

            public int getRejected() {
                return deniedCount;
            }

            public static void main(String[] args) {
                TokenBucket tb = new TokenBucket(10);

                IO.println("Start: " + tb.getTokens());
                IO.println("Consume 3: " + tb.tryConsume(3));
                IO.println("Consume 5: " + tb.tryConsume(5));
                IO.println("Consume 4: " + tb.tryConsume(4));
                IO.println("Remaining: " + tb.getTokens());

                tb.refill(5);
                IO.println("Refill 5: " + tb.getTokens());

                tb.refill(10);
                IO.println("Refill 10: " + tb.getTokens());
                IO.println("Allowed: " + tb.getAllowed());
                IO.println("Rejected: " + tb.getRejected());
            }
        }




    }
}
