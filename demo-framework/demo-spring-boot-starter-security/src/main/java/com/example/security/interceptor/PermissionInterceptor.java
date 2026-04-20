package com.example.security.interceptor;

import com.example.common.ResponseCode;
import com.example.common.exception.BusinessException;
import com.example.security.annotation.RequireLogin;
import com.example.security.annotation.RequirePermission;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;

@Component
public class PermissionInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        HandlerMethod handlerMethod = (HandlerMethod) handler;
        Method method = handlerMethod.getMethod();
        Class<?> clazz = method.getDeclaringClass();

        if (method.isAnnotationPresent(RequireLogin.class) || clazz.isAnnotationPresent(RequireLogin.class)) {
            if (request.getAttribute("userId") == null) {
                throw new BusinessException(ResponseCode.UNAUTHORIZED);
            }
        }

        RequirePermission requirePermission = method.getAnnotation(RequirePermission.class);
        if (requirePermission == null) {
            requirePermission = clazz.getAnnotation(RequirePermission.class);
        }

        if (requirePermission != null) {
            if (request.getAttribute("userId") == null) {
                throw new BusinessException(ResponseCode.UNAUTHORIZED);
            }
            // 这里可以根据实际业务检查权限
        }

        return true;
    }
}
