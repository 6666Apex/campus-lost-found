
package com.example.campuslostfound.controller;

import com.example.campuslostfound.common.Result;
import com.example.campuslostfound.config.TokenBlacklist;
import com.example.campuslostfound.dto.LoginResponse;
import com.example.campuslostfound.dto.UpdateUserRoleRequest;
import com.example.campuslostfound.entity.SysUser;
import com.example.campuslostfound.service.SysUserService;
import com.example.campuslostfound.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;
import com.example.campuslostfound.entity.LoginRequest;
import com.example.campuslostfound.entity.RegisterRequest;

@RestController
@RequestMapping("/users")
public class SysUserController {

    private final SysUserService sysUserService;
    private final TokenBlacklist tokenBlacklist;

    public SysUserController(
            SysUserService sysUserService,
            TokenBlacklist tokenBlacklist) {
        this.sysUserService = sysUserService;
        this.tokenBlacklist = tokenBlacklist;
    }

    // 用户注册
    @PostMapping("/register")
    public Result register(@RequestBody RegisterRequest request) {
        return Result.success(sysUserService.register(request));
    }

    // 用户登录
    @PostMapping("/login")
    public Result login(@RequestBody LoginRequest request) {

        SysUser sysUser = sysUserService.login(request);

        String token = JwtUtil.generateToken(
                sysUser.getId(),
                sysUser.getUsername(),
                sysUser.getRole()
        );

        LoginResponse response = new LoginResponse(
                sysUser.getId(),
                sysUser.getUsername(),
                sysUser.getNickname(),
                sysUser.getRole(),
                token
        );

        return Result.success(response);
    }

    // 用户退出登录
    @PostMapping("/logout")
    public Result logout(HttpServletRequest request) {

        // 1. 获取当前请求中的 Token
        String authorization = request.getHeader("Authorization");

        // 2. 提取 Token
        String token = authorization.substring(7);

        // 3. 解析 Token，获取过期时间
        Claims claims = JwtUtil.parseToken(token);

        // 4. 获取 Token 的过期时间（毫秒）
        long expirationTime = claims.getExpiration().getTime();

        // 5. 将 Token 和过期时间加入黑名单
        tokenBlacklist.add(token, expirationTime);

        // 6. 返回退出登录结果
        return Result.success("退出登录成功");
    }

    // 管理员查询所有用户
    @GetMapping
    public Result findAllUsers(HttpServletRequest request) {

        String role = (String) request.getAttribute("role");

        return Result.success(sysUserService.findAllUsers(role));
    }

    // 查询系统用户总数（登录用户均可访问）
    @GetMapping("/count")
    public Result countUsers() {
        return Result.success(sysUserService.countUsers());
    }

    // 管理员删除用户
    @DeleteMapping("/{id}")
    public Result deleteUser(
            @PathVariable Long id,
            HttpServletRequest request) {

        Long currentUserId = (Long) request.getAttribute("userId");
        String role = (String) request.getAttribute("role");

        return Result.success(
                sysUserService.deleteUser(id, currentUserId, role)
        );
    }

    // 管理员修改用户角色
    @PutMapping("/{id}/role")
    public Result updateUserRole(
            @PathVariable Long id,
            @RequestBody UpdateUserRoleRequest request,
            HttpServletRequest httpRequest) {

        Long currentUserId = (Long) httpRequest.getAttribute("userId");
        String currentRole = (String) httpRequest.getAttribute("role");
        String newRole = request.getRole();

        return Result.success(
                sysUserService.updateUserRole(
                        id,
                        newRole,
                        currentUserId,
                        currentRole
                )
        );
    }
}
