package com.xianren.utils;


import lombok.Data;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "xianren.niuzi")
public class MyUtils {
    private String size;
    private String weapon;
    private String hobby;
}
