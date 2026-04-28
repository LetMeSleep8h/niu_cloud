package com.peng.niu_picture.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.peng.niu_picture.model.dto.UserRegisterRequest;
import com.peng.niu_picture.model.entity.User;

/**
* @author 彭
* @description 针对表【user(用户)】的数据库操作Service
* @createDate 2026-04-25 16:23:27
*/
public interface UserService extends IService<User> {
    long userRegister(String userAccount, String userPassword, String checkPassword);
}
