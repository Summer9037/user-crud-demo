package com.baiwang.usercrud.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baiwang.usercrud.entity.User;
import com.baiwang.usercrud.mapper.UserMapper;
import com.baiwang.usercrud.service.UserService;
import org.springframework.stereotype.Service;

/**
 * User Service 实现
 *
 * ServiceImpl<M, T> 已经把 Mapper 注入好了，直接用 this.list() / this.save() 等
 *
 * @author Summer
 * @date 2026-07-12
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    // 默认实现就够用了，复杂业务再重写方法
}
