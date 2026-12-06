package com.example.campuslostfound.service;

import com.example.campuslostfound.common.PasswordUtil;
import com.example.campuslostfound.entity.LoginRequest;
import com.example.campuslostfound.entity.RegisterRequest;
import com.example.campuslostfound.entity.SysUser;
import com.example.campuslostfound.mapper.SysUserMapper;
import org.springframework.stereotype.Service;
import com.example.campuslostfound.dto.SysUserResponse;
import com.example.campuslostfound.exception.ForbiddenException;
import java.util.List;
import java.util.stream.Collectors;
import com.example.campuslostfound.exception.NotFoundException;

@Service
public class SysUserService {

    private final SysUserMapper sysUserMapper;

    public SysUserService(SysUserMapper sysUserMapper) {
        this.sysUserMapper = sysUserMapper;
    }

    // 根据用户名查询用户
    public SysUser findByUsername(String username) {
        return sysUserMapper.findByUsername(username);
    }

    // 用户注册
    public int register(RegisterRequest request) {

        // 检查用户名是否已经存在
        SysUser oldUser = sysUserMapper.findByUsername(request.getUsername());

        if (oldUser != null) {
            throw new IllegalArgumentException("用户名已经存在");
        }

        // 创建用户对象
        SysUser sysUser = new SysUser();

        sysUser.setUsername(request.getUsername());

        // 加密密码
        sysUser.setPassword(PasswordUtil.encode(request.getPassword()));

        sysUser.setNickname(request.getNickname());

        // 保存到数据库
        return sysUserMapper.insert(sysUser);
    }

    // 用户登录
    public SysUser login(LoginRequest request) {

        // 根据用户名查询用户
        SysUser sysUser = sysUserMapper.findByUsername(request.getUsername());

        // 判断用户是否存在
        if (sysUser == null) {
            throw new IllegalArgumentException("用户名不存在");
        }

        // 验证密码
        boolean matched = PasswordUtil.matches(
                request.getPassword(),
                sysUser.getPassword()
        );

        // 密码错误
        if (!matched) {
            throw new IllegalArgumentException("密码错误");
        }

        // 登录成功，返回用户信息
        return sysUser;
    }

    // 管理员查询所有用户
    public List<SysUserResponse> findAllUsers(String role) {

        // 1. 检查当前用户是否为管理员
        if (!"ADMIN".equals(role)) {
            throw new ForbiddenException("没有管理员权限");
        }

        // 2. 查询数据库中的所有用户
        List<SysUser> users = sysUserMapper.findAllUsers();

        // 3. 将 SysUser 转换成不包含密码的 SysUserResponse
        return users.stream()
                .map(user -> new SysUserResponse(
                        user.getId(),
                        user.getUsername(),
                        user.getNickname(),
                        user.getRole(),
                        user.getCreateTime()
                ))
                .collect(Collectors.toList());
    }

    // 管理员删除用户
    public int deleteUser(Long targetUserId, Long currentUserId, String role) {

        // 1. 检查当前用户是否为管理员
        if (!"ADMIN".equals(role)) {
            throw new ForbiddenException("没有管理员权限");
        }

        // 2. 禁止管理员删除自己的账号
        if (targetUserId.equals(currentUserId)) {
            throw new ForbiddenException("不能删除自己的管理员账号");
        }

        // 3. 执行删除
        int rows = sysUserMapper.deleteById(targetUserId);

        // 4. 判断用户是否存在
        if (rows == 0) {
            throw new NotFoundException("用户不存在");
        }

        return rows;
    }

    // 管理员修改用户角色
    public int updateUserRole(Long targetUserId, String newRole,
                              Long currentUserId, String currentRole) {

        // 1. 检查当前用户是否为管理员
        if (!"ADMIN".equals(currentRole)) {
            throw new ForbiddenException("没有管理员权限");
        }

        // 2. 禁止管理员修改自己的角色
        if (targetUserId.equals(currentUserId)) {
            throw new ForbiddenException("不能修改自己的角色");
        }

        // 3. 检查新角色是否合法
        if (!"USER".equals(newRole) && !"ADMIN".equals(newRole)) {
            throw new IllegalArgumentException("角色只能是USER或ADMIN");
        }

        // 4. 执行角色修改
        int rows = sysUserMapper.updateRole(targetUserId, newRole);

        // 5. 判断用户是否存在
        if (rows == 0) {
            throw new NotFoundException("用户不存在");
        }

        return rows;
    }
    // 查询系统用户总数
    public int countUsers() {
        return sysUserMapper.countUsers();
    }

}