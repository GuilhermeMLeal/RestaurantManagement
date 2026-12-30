package br.com.restaurantManagement.domain.entities.user;

public enum UserRule {
    ADMIN(0),
    OWNER(1),
    CLIENT(2);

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