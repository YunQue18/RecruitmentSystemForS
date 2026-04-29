package com.cn.start.permission;

import java.lang.annotation.*;

//用于标记一些controller下的方法的访问权限级别。
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Documented     // 在生成javac时显示该注解的信息
@Inherited
public @interface Access {
    AccessLevel level() default AccessLevel.LOGIN; //默认为ALL
}
