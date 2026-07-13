package com.baiwang.usercrud.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baiwang.usercrud.entity.User;

/**
 * User Service 接口
 *
 * 继承 IService 后获得通用 CRUD + 批量操作 + 链式查询
 *
 * @author Summer
 * @date 2026-07-12
 */
public interface UserService extends IService<User> {
    // 业务方法放这里（除了通用 CRUD 之外的）
}
