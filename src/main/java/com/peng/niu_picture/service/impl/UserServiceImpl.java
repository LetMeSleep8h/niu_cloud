package com.peng.niu_picture.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.peng.niu_picture.domain.User;
import com.peng.niu_picture.service.UserService;
import com.peng.niu_picture.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author 彭
* @description 针对表【user(用户)】的数据库操作Service实现
* @createDate 2026-04-25 16:23:27
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

}




