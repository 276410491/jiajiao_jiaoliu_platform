package com.jiajiao.annotation;

import java.lang.annotation.*;

/**
 * 跳过JWT认证注解
 * 可以标注在类或方法上
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SkipAuth {
    /**
     * 跳过原因描述（可选）
     */
    String value() default "";
}