package com.czx;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class 日志 {
    private static final Logger Log= LoggerFactory.getLogger(日志.class);
    @Test
    void testLogback() {
        Log.info("这是一条info日志");



    }

}
