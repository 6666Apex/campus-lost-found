
package com.example.campuslostfound.config;

import com.example.campuslostfound.utils.JwtUtil;
import com.example.campuslostfound.entity.SysUser;
import com.example.campuslostfound.mapper.SysUserMapper;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    private final SysUserMapper sysUserMapper;
    private final TokenBlacklist tokenBlacklist;

    public JwtInterceptor(
            SysUserMapper sysUserMapper,
            TokenBlacklist tokenBlacklist) {
        this.sysUserMapper = sysUserMapper;
        this.tokenBlacklist = tokenBlacklist;
    }

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        // 0. 放行浏览器跨域预检请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String requestURI = request.getRequestURI();

        // 1. 登录和注册接口不需要 Token
        if ("/users/login".equals(requestURI)
                || "/users/register".equals(requestURI)) {
            return true;
        }

        // 2. 获取请求头中的 Token
        String authorization = request.getHeader("Authorization");

        // 3. 判断是否携带 Token
        if (authorization == null
                || !authorization.startsWith("Bearer ")) {

            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");

            response.getWriter().write(
                    "{\"code\":401,\"message\":\"请先登录\",\"data\":null}"
            );

            return false;
        }

        // 4. 提取 Token
        String token = authorization.substring(7);

        // 5. 检查 Token 是否已经退出登录
        if (tokenBlacklist.contains(token)) {

            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");

            response.getWriter().write(
                    "{\"code\":401,\"message\":\"登录状态已失效，请重新登录\",\"data\":null}"
            );

            return false;
        }

        Claims claims;

        try {

            // 6. 验证并解析 Token
            claims = JwtUtil.parseToken(token);

        } catch (Exception e) {

            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");

            response.getWriter().write(
                    "{\"code\":401,\"message\":\"登录令牌无效或已过期\",\"data\":null}"
            );

            return false;
        }

        // 7. 从 Token 中获取用户名
        String username = claims.getSubject();

        // 8. 查询数据库中的最新用户信息
        SysUser sysUser = sysUserMapper.findByUsername(username);

        // 9. 判断用户是否还存在
        if (sysUser == null) {

            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");

            response.getWriter().write(
                    "{\"code\":401,\"message\":\"用户不存在或账号已失效\",\"data\":null}"
            );

            return false;
        }

        // 10. 使用数据库中的最新用户信息
        request.setAttribute("userId", sysUser.getId());
        request.setAttribute("username", sysUser.getUsername());
        request.setAttribute("role", sysUser.getRole());

        return true;
    }
}
