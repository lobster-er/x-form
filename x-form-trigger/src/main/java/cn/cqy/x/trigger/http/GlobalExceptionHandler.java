package cn.cqy.x.trigger.http;

import cn.cqy.x.api.response.Response;
import cn.cqy.x.types.enums.ResponseCode;
import cn.cqy.x.types.exception.AppException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/**
 * 全局异常处理
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(AppException.class)
    public Response<Void> handleAppException(AppException e) {
        return Response.<Void>builder()
                .code(e.getCode())
                .info(e.getInfo() == null ? e.getMessage() : e.getInfo())
                .build();
    }

    /**
     * 静态资源不存在（如浏览器自动请求 favicon.ico）。
     * 本服务为纯 API 后端，无静态资源，直接返回 404，不记录错误日志。
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Void> handleNoResourceFound(NoResourceFoundException e) {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(Exception.class)
    public Response<Void> handleException(Exception e) {
        log.error("系统异常", e);
        return Response.<Void>builder()
                .code(ResponseCode.UN_ERROR.getCode())
                .info(e.getMessage() == null ? ResponseCode.UN_ERROR.getInfo() : e.getMessage())
                .build();
    }

}
