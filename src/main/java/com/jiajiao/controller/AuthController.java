package com.jiajiao.controller;

import com.jiajiao.annotation.SkipAuth;
import com.jiajiao.component.TokenBlacklistService;
import com.jiajiao.entity.dto.LoginDTO;
import com.jiajiao.entity.dto.RegisterDTO;
import com.jiajiao.entity.po.User;
import com.jiajiao.entity.vo.ResultVO;
import com.jiajiao.service.UserService;
import com.jiajiao.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@Validated
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private TokenBlacklistService tokenBlacklistService;

    @Autowired
    private JwtUtil jwtUtil;

    @Value("${jwt.header:token}")
    private String jwtHeader;

    @SkipAuth
    @PostMapping("/register")
    public ResultVO<?> register(@Valid @RequestBody RegisterDTO registerDTO) {
        try {
            User user = userService.register(registerDTO);

            Map<String, Object> data = new HashMap<>();
            data.put("userId", user.getUserId());
            data.put("username", user.getUsername());
            data.put("token", jwtUtil.generateToken(user.getUserId(),user.getUsername()));

            return ResultVO.success("注册成功", data);
        } catch (RuntimeException e) {
            return ResultVO.error(e.getMessage());
        }
    }
    @SkipAuth
    @PostMapping("/login")
    public ResultVO<?> login(@Valid @RequestBody LoginDTO loginDTO) {
        try {
            User user = userService.login(loginDTO.getUsername(), loginDTO.getPassword());
            Map<String, Object> data = new HashMap<>();
            data.put("userId", user.getUserId());
            data.put("username", user.getUsername());
            data.put("role", user.getRole());
            data.put("token", jwtUtil.generateToken(user.getUserId(),user.getUsername()));
            return ResultVO.success("登录成功", data);
        } catch (RuntimeException e) {
            return ResultVO.error(e.getMessage());
        }
    }

    @RequestMapping("/logout")
    public ResultVO<?> logout(HttpServletRequest request,@RequestHeader(value = "token", required = false) String token){
        // 如果 @RequestHeader 没获取到，从 request 中获取
        if (token == null) {
            token = request.getHeader(jwtHeader);
        }
        if (token == null) {
            token = request.getHeader("Authorization");
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
        }
        if (token==null){
            return ResultVO.error("未提供token");
        }
        try {
            // 验证 token 是否有效
            if (!jwtUtil.isTokenValid(token)){
                return ResultVO.error("token无效");
            }
            // 获取 token 剩余有效时间
            Long remainingTime = jwtUtil.getRemainingTime(token);
            // 将 token 加入黑名单
            tokenBlacklistService.addToBlacklist(token, remainingTime);
            return ResultVO.success("退出成功");
        }catch (Exception e){
            return ResultVO.error("退出失败");
        }
    }


}