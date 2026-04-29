package com.jiajiao.utils;
import com.jiajiao.annotation.SkipAuth;
import com.jiajiao.component.TokenBlacklistService;
import com.jiajiao.entity.po.User;
import com.jiajiao.service.UserService;
import com.jiajiao.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Method;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    @Autowired
    private TokenBlacklistService tokenBlacklistService;

    // 从配置读取 header 名称，默认 token
    @Value("${jwt.header:token}")
    private String jwtHeader;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {


        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        Method method = handlerMethod.getMethod();

        // 检查是否需要跳过验证
        if (method.isAnnotationPresent(SkipAuth.class)) {
            return true;
        }

        String token = request.getHeader(jwtHeader);
        if (token == null) {
            // 兼容 Authorization: Bearer ...
            token = request.getHeader("Authorization");
        }
        if (token == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        try {
            // 1. 检查 token 是否在黑名单中
            if (tokenBlacklistService.isBlacklisted(token)) {
                sendJsonError(response, 401, "token已失效，请重新登录");
                return false;
            }
            // 2. 验证 token 的有效性
            if (!jwtUtil.validateToken(token)) {
                sendJsonError(response, 401, "token无效或已过期");
                return false;
            }
            // 3. 直接从token中解析用户信息
            Long userId = jwtUtil.getUserIdFromToken(token);
            String username = jwtUtil.getUsernameFromToken(token);

            request.setAttribute("userId", userId);
            request.setAttribute("username", username);
            return true;
        } catch (Exception e) {
            sendJsonError(response, 401, "token解析失败");
            return false;
        }
    }

    private void sendJsonError(HttpServletResponse response, int code, String message)
            throws IOException {
        response.setStatus(code);
        response.setContentType("application/json;charset=UTF-8");
        String json = String.format("{\"code\":%d,\"message\":\"%s\"}", code, message);
        response.getWriter().write(json);
    }
}