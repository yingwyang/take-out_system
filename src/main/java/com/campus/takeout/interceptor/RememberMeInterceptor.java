package com.campus.takeout.interceptor;

import com.campus.takeout.entity.User;
import com.campus.takeout.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@Component
public class RememberMeInterceptor implements HandlerInterceptor {

    @Autowired
    private UserMapper userMapper;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false); // 不创建新的Session
        
        // 检查是否是登录、注册或首页相关路径
        String uri = request.getRequestURI();
        if (uri.equals("/login") || uri.equals("/register") || uri.startsWith("/css/") || uri.startsWith("/js/") || uri.startsWith("/images/")) {
            return true;
        }
        
        // 如果已经有Session且已登录，直接放行
        if (session != null && session.getAttribute("user") != null) {
            return true;
        }
        
        // 没有Session或没有登录，检查记住我Cookie
        Cookie[] cookies = request.getCookies();
        String rememberUsername = null;
        String rememberToken = null;
        
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("remember_username".equals(cookie.getName())) {
                    rememberUsername = URLDecoder.decode(cookie.getValue(), StandardCharsets.UTF_8);
                }
                if ("remember_token".equals(cookie.getName())) {
                    rememberToken = cookie.getValue();
                }
            }
        }
        
        // 如果存在记住我Cookie，自动登录
        if (rememberUsername != null && rememberToken != null) {
            User user = userMapper.selectByUsername(rememberUsername);
            if (user != null && user.getStatus() == 1) {
                if (session == null) {
                    session = request.getSession();
                }
                session.setAttribute("user", user);
            }
        }
        
        return true;
    }
}
