package br.com.restaurantManagement.entities;

import lombok.Getter;
import java.util.Arrays;

@Getter
public enum UserRule {
    OWNER(0),
    CLIENT(1);

    private final int code;

    UserRule(int code) {
        this.code = code;
    }

    public static UserRule fromCode(int code) {
        return Arrays.stream(values())
                .filter(rule -> rule.code == code)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid user rule: " + code
                ));
    }
}