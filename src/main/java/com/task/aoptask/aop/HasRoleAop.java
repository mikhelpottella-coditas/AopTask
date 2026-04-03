package com.task.aoptask.aop;

import lombok.extern.apachecommons.CommonsLog;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class HasRoleAop {

    @Before("execution(* com.task.aoptask.Order.*(..))")
    public void beforeHasRole(JoinPoint joinPoint) {

       Object args = joinPoint.getArgs();
    }


}
