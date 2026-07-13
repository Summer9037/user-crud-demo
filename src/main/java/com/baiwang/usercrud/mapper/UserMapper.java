package com.baiwang.usercrud.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baiwang.usercrud.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * User Mapper
 *
 * 继承 BaseMapper 后，免费获得：
 * - insert(T)
 * - deleteById(Serializable)
 * - updateById(T)
 * - selectById(Serializable)
 * - selectList(Wrapper)
 * - selectCount(Wrapper)
 * - selectPage(IPage, Wrapper)
 * 等等 20+ 通用方法
 *
 * @author Summer
 * @date 2026-07-12
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    // 这里不用写一行 SQL，复杂的查询再用 XML 或 @Select 注解
}
