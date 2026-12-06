package com.example.campuslostfound.mapper;

import com.example.campuslostfound.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface SysUserMapper {

    // 根据用户名查询用户
    @Select("""
            SELECT
                id,
                username,
                password,
                nickname,
                role,
                create_time AS createTime
            FROM sys_user
            WHERE username = #{username}
            """)
    SysUser findByUsername(String username);

    // 注册新用户
    @Insert("""
            INSERT INTO sys_user (username, password, nickname)
            VALUES (#{username}, #{password}, #{nickname})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(SysUser sysUser);

    // 查询所有用户（不查询密码）
    @Select("""
            SELECT
                id,
                username,
                nickname,
                role,
                create_time AS createTime
            FROM sys_user
            ORDER BY id ASC
            """)
    List<SysUser> findAllUsers();

    // 根据用户ID删除用户
    @Delete("""
        DELETE FROM sys_user
        WHERE id = #{id}
        """)
    int deleteById(Long id);

    // 修改用户角色
    @Update("""
        UPDATE sys_user
        SET role = #{role}
        WHERE id = #{id}
        """)
    int updateRole(
            @org.apache.ibatis.annotations.Param("id") Long id,
            @org.apache.ibatis.annotations.Param("role") String role
    );

    // 查询系统用户总数
    @Select("""
        SELECT COUNT(*)
        FROM sys_user
        """)
    int countUsers();

}

