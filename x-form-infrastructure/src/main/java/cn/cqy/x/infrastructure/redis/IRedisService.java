package cn.cqy.x.infrastructure.redis;

/**
 * Redis 服务端口
 */
public interface IRedisService {

    void set(String key, String value, long timeoutSeconds);

    String get(String key);

    void del(String key);

    boolean exists(String key);

}
