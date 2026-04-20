package com.example.system.mapper;

import com.example.system.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {

    User selectById(@Param("id") Long id);

    User selectByUsername(@Param("username") String username);

    List<User> selectList();

    List<User> selectPage(@Param("offset") int offset, @Param("limit") int limit);

    long selectCount();

    int insert(User user);

    int updateById(User user);

    int deleteById(@Param("id") Long id);
}
