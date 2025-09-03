package com.xlx.xg.user.mapper;

import com.xlx.xg.user.entity.UserEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    // insert a new user
    void register(UserEntity user);

    // query user with Email
    UserEntity findByEmail(String email);
}
