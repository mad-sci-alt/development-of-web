package com.ebusi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;

/**
 * @author 张 书航
 */
@SpringBootTest
public class RedisConnectionTest {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Test
    public void testRedisOperation() {
        String key = "user:token:1001";
        String value = "abcdefg-token-value";

        stringRedisTemplate.opsForValue().set(key, value);
        System.out.println(">> 写入Redis成功");

        String res = stringRedisTemplate.opsForValue().get(key);
        System.out.println(">> 从redis读到的值：" + res);

        assert value.equals(res);
    }
}
