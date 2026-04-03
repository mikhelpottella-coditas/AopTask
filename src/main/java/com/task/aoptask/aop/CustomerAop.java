//package com.task.aoptask.aop;
//
//import com.task.aoptask.dao.CustomerRepo;
//import com.task.aoptask.dao.LoggingRepo;
//import com.task.aoptask.entity.Customer;
//import com.task.aoptask.entity.Logging;
//import com.task.aoptask.exception.CustomException;
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import org.aspectj.lang.JoinPoint;
//import org.aspectj.lang.ProceedingJoinPoint;
//import org.aspectj.lang.annotation.Around;
//import org.aspectj.lang.annotation.Aspect;
//import org.aspectj.lang.annotation.Before;
//import org.springframework.http.HttpStatus;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//
//@Aspect
//@Component
//@RequiredArgsConstructor
//
//public class CustomerAop {
//
//    private final CustomerRepo repo;
//    private final LoggingRepo loggingRepo;
//
//
//    @Before("execution(* com.task.aoptask.controller.*.*(Long id,..))")
//    public void logManager(JoinPoint jp){
//        Object args[] = jp.getArgs();
//
//        Long id =(Long) args[0];
//        System.out.println("customer id >>>>"+id);
//
//        // to validate user
//        Customer customer = repo.findById(id).orElseThrow(()-> new CustomException(HttpStatus.UNAUTHORIZED,"user are not allowed"));
//        System.out.println("method called: " +jp.getSignature().getName());
//        System.out.println("the ID of the User is : "+id);
//        System.out.println("the user is the customer and given access");
//
//        Logging log = new Logging();
//        log.addLogs("method called: " +jp.getSignature().getName());
//        log.addLogs("the ID of the User is : "+id);
//        log.addLogs("the user is the customer and given access");
//        loggingRepo.save(log);
//
//
//    }
//
//
//
//}
