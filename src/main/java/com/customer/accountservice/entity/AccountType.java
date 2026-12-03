package com.customer.accountservice.entity;

public enum AccountType {

    SAVINGS("S", "Savings"),
    CHECKING("C", "Checking");

    private final String code;
    private final String displayName;

    AccountType(String code, String displayName) {
        this.code = code;
        this.displayName = displayName;
    }

    public String getCode() {
        return code;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static AccountType fromCode(String code) {
        for (AccountType type : values()) {
            if (type.code.equalsIgnoreCase(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Account type must be S or C");
    }
}
