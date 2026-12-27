package br.com.restaurantManagement.domain.entities.user;

public enum UserRule {
    CLIENT(0),
    OWNER(1);

    private final int code;

    UserRule(int code) {
        this.code = code;
    }

    public static UserRule fromCode(int code) {
        for (UserRule rule : values()) {
            if (rule.getCode() == code) {
                return rule;
            }
        }

        throw new IllegalArgumentException(
                "Invalid user rule code: " + code);
    }

    public int getCode() {
        return code;
    }
}