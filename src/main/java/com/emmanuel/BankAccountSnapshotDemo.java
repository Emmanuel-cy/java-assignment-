package com.emmanuel;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class BankAccountSnapshotDemo {
    static void main() {

    }
        private final String accountId;
        private final String isoCurrency;
        private final BigDecimal closingBalance;
        private final int transactionCount;

    public BankAccountSnapshotDemo(String accountId, String isoCurrency,
                BigDecimal closingBalance, int transactionCount){

            this.accountId = Objects.requireNonNull(accountId, "Account ID cannot be null");

            if (accountId.isBlank()) {
                throw new IllegalArgumentException("Invalid accountId");
            }

            Objects.requireNonNull(isoCurrency, "Currency cannot be null");
            isoCurrency = isoCurrency.trim().toUpperCase();

            if (isoCurrency.length() != 3) {
                throw new IllegalArgumentException("Invalid currency code");
            }

            this.isoCurrency = isoCurrency;

            Objects.requireNonNull(closingBalance, "Closing balance cannot be null");

            if (closingBalance.signum() < 0) {
                throw new IllegalArgumentException("Invalid closingBalance");
            }

            this.closingBalance = closingBalance.setScale(2, RoundingMode.HALF_UP);

            if (transactionCount < 0) {
                throw new IllegalArgumentException("Invalid transactionCount");
            }

            this.transactionCount = transactionCount;
        }

        public String getAccountId () {
            return accountId;
        }

        public String getIsoCurrency () {
            return isoCurrency;
        }

        public BigDecimal getClosingBalance () {
            return closingBalance;
        }

        public int getTransactionCount () {
            return transactionCount;
        }

        @Override
        public boolean equals (Object o){
            if (this == o) return true;
            if (!(o instanceof BankAccountSnapshotDemo that)) return false;

            return transactionCount == that.transactionCount
                    && accountId.equals(that.accountId)
                    && isoCurrency.equals(that.isoCurrency)
                    && closingBalance.compareTo(that.closingBalance) == 0;
        }

        @Override
        public int hashCode () {
            return Objects.hash(accountId, isoCurrency,
                    closingBalance.stripTrailingZeros(), transactionCount);
        }

        @Override
        public String toString () {
            return "BankAccountSnapshot{" +
                    "accountId='" + accountId + '\'' +
                    ", isoCurrency='" + isoCurrency + '\'' +
                    ", closingBalance=" + closingBalance +
                    ", transactionCount=" + transactionCount +
                    '}';
        }
    }


