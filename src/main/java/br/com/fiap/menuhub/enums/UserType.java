package br.com.fiap.menuhub.enums;

import lombok.Getter;

@Getter
public enum UserType {
    CUSTOMER(1),
    RESTAURANT_OWNER(2);

    private final int code;

    UserType(int code) {
        this.code = code;
    }

    public static UserType fromCode(int code) {
        for (UserType type : values()) {
            if (type.code == code) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid UserType code: " + code);
    }

}
