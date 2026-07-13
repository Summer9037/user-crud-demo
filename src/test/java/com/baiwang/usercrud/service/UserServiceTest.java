package com.baiwang.usercrud.service;

import com.baiwang.usercrud.entity.User;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * UserService 单元测试
 *
 * @SpringBootTest 会加载完整的 Spring 上下文
 * @TestMethodOrder 控制测试方法执行顺序
 *
 * @author Summer
 * @date 2026-07-12
 */
@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class UserServiceTest {

    @Autowired
    private UserService userService;

    @Test
    @Order(1)
    void testList() {
        List<User> list = userService.list();
        assertNotNull(list, "用户列表不应为 null");
        assertTrue(list.size() > 0, "用户列表应至少 1 条");
        System.out.println("✅ 用户总数：" + list.size());
    }

    @Test
    @Order(2)
    void testInsert() {
        User user = new User();
        user.setName("测试用户-Summer");
        user.setAge(22);
        user.setEmail("test@baiwang.com");

        boolean ok = userService.save(user);
        assertTrue(ok, "保存应成功");
        assertNotNull(user.getId(), "保存后应有 ID");
        System.out.println("✅ 新增用户 ID = " + user.getId());
    }

    @Test
    @Order(3)
    void testGetById() {
        User user = userService.getById(1L);
        assertNotNull(user, "应能查到 ID=1 的用户");
        assertEquals("Summer", user.getName(), "ID=1 用户名应是 Summer");
        System.out.println("✅ ID=1 用户：" + user.getName() + " / " + user.getEmail());
    }

    @Test
    @Order(4)
    void testUpdate() {
        User user = new User();
        user.setId(1L);
        user.setName("Summer-Updated");
        user.setAge(24);

        boolean ok = userService.updateById(user);
        assertTrue(ok, "更新应成功");

        User updated = userService.getById(1L);
        assertEquals("Summer-Updated", updated.getName(), "更新后名字应改变");
        System.out.println("✅ 更新后 ID=1 用户：" + updated.getName());
    }

    @Test
    @Order(5)
    void testDelete() {
        // 逻辑删除（不会真删表记录，只把 deleted 改成 1）
        boolean ok = userService.removeById(4L);
        assertTrue(ok, "删除应成功");

        User deleted = userService.getById(4L);
        assertNull(deleted, "逻辑删除后应查不到");
        System.out.println("✅ 逻辑删除 ID=4 用户成功");
    }
}
