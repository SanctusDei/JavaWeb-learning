package com.sanctusdei.interceptor;


import com.ctc.wstx.util.StringUtil;
import com.sanctusdei.utils.CurrentHolder;
import com.sanctusdei.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class TokenInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             @NonNull HttpServletResponse response,
                             @NonNull Object handler) {
        // 1. 获取JWT令牌
        String jwt = request.getHeader("token");

        // 2. 判断令牌是否存在
        if (!StringUtils.hasText(jwt)) {

            log.debug("JWT 令牌为空, 拒绝访问");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        // 3. 校验 JWT 令牌
        try {
            Claims claims = JwtUtils.parseJwt(jwt);

            Integer empId = claims.get("id", Integer.class);

            if (empId == null) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return false;
            }

            // 保存当前登录员工 ID
            CurrentHolder.setCurrentId(empId);

        } catch (JwtException | IllegalArgumentException e) {
            log.warn("JWT 校验失败: {}", e.getClass().getSimpleName());
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        // 4. 放行请求
        log.debug("JWT 校验成功，放行请求");
        return true;
    }
}
