package cn.cqy.x.trigger.http;

import cn.cqy.x.api.response.Response;
import cn.cqy.x.types.enums.ResponseCode;
import com.alibaba.fastjson.JSON;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 管理端访问令牌校验拦截器
 */
@Component
public class AdminAuthInterceptor implements HandlerInterceptor {

    private static final String HEADER = "X-Admin-Token";

    @Value("${admin.token:x-form-admin-2026}")
    private String adminToken;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 预检请求直接放行
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String token = request.getHeader(HEADER);
        if (token == null || !token.equals(adminToken)) {
            response.setContentType("application/json;charset=UTF-8");
            response.setStatus(HttpServletResponse.SC_OK);
            Response<Void> body = Response.<Void>builder()
                    .code(ResponseCode.TOKEN_INVALID.getCode())
                    .info(ResponseCode.TOKEN_INVALID.getInfo())
                    .build();
            response.getWriter().write(JSON.toJSONString(body));
            return false;
        }
        return true;
    }

}
