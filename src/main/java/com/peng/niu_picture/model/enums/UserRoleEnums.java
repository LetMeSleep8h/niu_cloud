package com.peng.niu_picture.model.enums;

import lombok.Getter;

@Getter
public enum UserRoleEnums {
    ADMIN("管理员","admin"),
    USER("用户","user");
    private final String text;
    private final String value;
    UserRoleEnums(String text, String value) {
        this.text = text;
        this.value = value;
    }
    public static UserRoleEnums getEnumByValue(String value) {
        for (UserRoleEnums role : UserRoleEnums.values()) {
            if (role.getValue().equals(value)) {
                return role;
            }
        }
        return null;
    }
}
