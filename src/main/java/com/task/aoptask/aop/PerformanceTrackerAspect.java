//package com.task.aoptask.aop;
//
//import com.task.aoptask.dao.LoggingRepo;
//import com.task.aoptask.entity.Logging;
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.annotation.Around;
//import org.aspectj.lang.annotation.Aspect;
//import org.springframework.stereotype.Component;
//
//
//@Aspect
//@Component
//@RequiredArgsConstructor
//public class PerformanceTrackerAspect {
//
//    private final LoggingRepo loggingRepo;
//
//    @Around(value = "execution(* com.task.aoptask.*.*.*(..))")
//    public Object around(ProceedingJoinPoint jp) throws Throwable {
//        long start = System.currentTimeMillis();
//
//        Object result = jp.proceed();
//
//        long end = System.currentTimeMillis();
//        System.out.println(
//                "execution time is "+ (end-start)
//        );
//
//        Logging log = new Logging();
//        log.addLogs( "execution time is "+ (end-start));
//        loggingRepo.save(log);
//
//        return result;
//    }
//}
