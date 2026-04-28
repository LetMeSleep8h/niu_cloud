package com.peng.niu_picture.controller;

import com.peng.niu_picture.common.BaseResponse;
import com.peng.niu_picture.common.ResultUtils;
import com.peng.niu_picture.exception.ErrorCode;
import com.peng.niu_picture.exception.ThrowUtils;
import com.peng.niu_picture.model.dto.UserRegisterRequest;
import com.peng.niu_picture.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    UserService userService;
    @PostMapping("/register")
    public BaseResponse<Long> userRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        ThrowUtils.throwIf(userRegisterRequest == null, ErrorCode.PARAMS_ERROR,"请求体无参数");
        String userAccount = userRegisterRequest.getUserAccount();
        String userPassword = userRegisterRequest.getUserPassword();
        String checkPassword = userRegisterRequest.getCheckPassword();
        return ResultUtils.success(userService.userRegister(userAccount,userPassword,checkPassword));
    }

}
