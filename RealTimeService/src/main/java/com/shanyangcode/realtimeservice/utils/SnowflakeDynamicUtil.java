package com.shanyangcode.realtimeservice.utils;


import cn.hutool.core.lang.Snowflake;
import cn.hutool.core.util.IdUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 雪花 ID 生成工具类
 *
 * @author shanyang
 */


@Component
public class SnowflakeDynamicUtil {

    private static Snowflake snowflake;

    public SnowflakeDynamicUtil(@Value("${snowflake.workerId}") long workerId,
                                @Value("${snowflake.datacenterId}") long dataCenterId) {
        snowflake = IdUtil.getSnowflake(workerId, dataCenterId);
    }

    public static long nextId() {
        return snowflake.nextId();
    }
}