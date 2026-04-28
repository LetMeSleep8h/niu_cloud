package com.peng.niu_picture.model.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserRegisterRequest implements Serializable {

    private static final long serialVersionUID = 8859329328051460702L;
    private String userAccount;
    private String userPassword;
    private String checkPassword;
}
