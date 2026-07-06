package cn.cqy.x.trigger.http;

import cn.cqy.x.api.response.Response;
import cn.cqy.x.types.enums.ResponseCode;

/**
 * 统一响应构造工具
 */
public final class Results {

    private Results() {
    }

    public static <T> Response<T> ok(T data) {
        return Response.<T>builder()
                .code(ResponseCode.SUCCESS.getCode())
                .info(ResponseCode.SUCCESS.getInfo())
                .data(data)
                .build();
    }

    public static Response<Void> ok() {
        return ok(null);
    }

    public static Response<Void> error(ResponseCode code) {
        return Response.<Void>builder()
                .code(code.getCode())
                .info(code.getInfo())
                .build();
    }

}
