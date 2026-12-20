package com.sanctusdei.filter;


import com.ctc.wstx.util.StringUtil;
import com.sanctusdei.utils.JwtUtils;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.io.IOException;


@Slf4j
//@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException , ServletException {

        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) resp;

        // 1. 获取请求路径
        String uri = request.getRequestURI();

        // 2. 登录接口直接放行
        if (uri.equals(request.getContextPath() + "/login") && "POST".equals(request.getMethod())) {

            log.debug("登录请求，直接放行");
            chain.doFilter(request, response);

        }

        // 3. 获取 JWT 令牌
        String jwt = request.getHeader("token");

        // 4.判断令牌是否存在
        if (!StringUtils.hasText(jwt)) {

            log.debug("JWT 令牌为空, 拒绝访问");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;

        }

        // 5.校验 JWT 令牌
        try {

            JwtUtils.parseJwt(jwt);

        } catch (JwtException | IllegalArgumentException e) {

            log.warn("JWT 校验失败: {}", e.getClass().getSimpleName());
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;

        }

        // 6. 校验成功，放行请求
        log.debug("JWT 校验成功, 放行请求");

        chain.doFilter(request, response);


    }

}
