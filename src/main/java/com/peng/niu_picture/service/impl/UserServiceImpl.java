package com.peng.niu_picture.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.EncryptUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.peng.niu_picture.exception.ErrorCode;
import com.peng.niu_picture.exception.ThrowUtils;
import com.peng.niu_picture.model.entity.User;
import com.peng.niu_picture.service.UserService;
import com.peng.niu_picture.mapper.UserMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

/**
* @author 彭
* @description 针对表【user(用户)】的数据库操作Service实现
* @createDate 2026-04-25 16:23:27
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    @Override
    public long userRegister(String userAccount, String userPassword, String checkPassword) {
//       效验
        ThrowUtils.throwIf(userAccount.length()<4, ErrorCode.PARAMS_ERROR,"账号过短");
        ThrowUtils.throwIf(userPassword.length()<8,ErrorCode.PARAMS_ERROR,"密码过短");
        ThrowUtils.throwIf(!checkPassword.equals(userPassword),ErrorCode.PARAMS_ERROR,"两次密码不同");
//       检擦是否有相同用户
        LambdaQueryWrapper<User> queryWrapper = new QueryWrapper<User>().lambda();
        queryWrapper.eq(User::getUserAccount,userAccount);
        ThrowUtils.throwIf(this.count(queryWrapper)>0,ErrorCode.PARAMS_ERROR,"当前用户已存在");
//       加密
        String encryptPassword = getEncryptPassword(userPassword);
//       存储
        User user = new User();
        user.setUserAccount(userAccount);
        user.setUserPassword(encryptPassword);
        user.setUserName("小牛");
        boolean result = this.save(user);
        ThrowUtils.throwIf(!result,ErrorCode.OPERATION_ERROR,"注册失败");
        return user.getId();
    }
    private String getEncryptPassword(String userPassword) {
        final String SALT = "niu_niu_cloud";
        return DigestUtils.md5DigestAsHex((SALT+userPassword+SALT).getBytes());
    }
}




