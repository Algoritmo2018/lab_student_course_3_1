package com.student.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import com.student.core.Student;

@Component
@Aspect
public class StudentAspect {

    private Logger LOG = LoggerFactory.getLogger(this.getClass().getSimpleName());

    @Pointcut("execution(* com.student.service.*.*(..))")
    public void log() {
    }

    @Before("log()")
    public void before(JoinPoint joinPoint) {
        LOG.info("StudentAspect : Invoked Method Before->" + joinPoint.getSignature().getName());
    }

    @After("log()")
    public void after(JoinPoint joinPoint) {
        LOG.info("StudentAspect : Invoked Method After->" + joinPoint.getSignature().getName());
    }

    @Around("log() && args(id)")
    public Object around(ProceedingJoinPoint jp, long id) throws Throwable {
        LOG.info("StudentAspect : Around before->" + jp.getSignature().getName() + " with id " + id);
        Student student = (Student) jp.proceed();
        LOG.info("StudentAspect : Around after->" + student.getFirstName() + " " + student.getSurname());
        return student;
    }
}