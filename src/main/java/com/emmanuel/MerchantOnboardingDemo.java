package com.emmanuel;
import java.math.BigDecimal;

public class MerchantOnboardingDemo {
    static void main() {
    }



            private static final BigDecimal UNVERIFIED_CAP = new BigDecimal("500.00");
            private static final BigDecimal ENTERPRISE_CAP = new BigDecimal("100000.00");

            private final String merchantId;
            private final String legalName;
            private BigDecimal dailyLimit;
            private boolean verified;

            public MerchantOnboardingDemo(String merchantId, String legalName, BigDecimal dailyLimit, boolean verified) {
                if (isBlank(merchantId)) {
                    throw new IllegalArgumentException("Merchant ID is required");
                }
                if (isBlank(legalName)) {
                    throw new IllegalArgumentException("Legal name is required");
                }
                if (dailyLimit == null || dailyLimit.signum() <= 0) {
                    throw new IllegalArgumentException("Daily limit must be positive");
                }
                if (!verified && dailyLimit.compareTo(UNVERIFIED_CAP) > 0) {
                    throw new IllegalArgumentException("Unverified limit cannot exceed " + UNVERIFIED_CAP);
                }

                this.merchantId = merchantId.trim();
                this.legalName = legalName.trim();
                this.dailyLimit = dailyLimit;
                this.verified = verified;
            }

            public MerchantOnboardingDemo(String merchantId, String legalName) {
                this(merchantId, legalName, UNVERIFIED_CAP, false);
            }

            public static MerchantOnboardingDemo verifiedEnterprise(String merchantId, String legalName) {
                return new MerchantOnboardingDemo(merchantId, legalName, ENTERPRISE_CAP, true);
            }

            public void verifyKyc(BigDecimal updatedLimit) {
                if (updatedLimit == null || updatedLimit.compareTo(UNVERIFIED_CAP) <= 0) {
                    throw new IllegalArgumentException("Verified accounts require a limit above " + UNVERIFIED_CAP);
                }
                this.dailyLimit = updatedLimit;
                this.verified = true;
            }

            private static boolean isBlank(String value) {
                return value == null || value.trim().isEmpty();
            }

            public String getMerchantId() {
                return merchantId;
            }

            public String getLegalName() {
                return legalName;
            }

            public BigDecimal getDailyLimit() {
                return dailyLimit;
            }

            public boolean isVerified() {
                return verified;
            }
        }
