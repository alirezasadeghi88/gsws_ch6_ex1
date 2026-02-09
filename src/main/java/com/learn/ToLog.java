package com.learn;

import org.springframework.stereotype.Repository;

import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Repository(RetentionPolicy.RUNTIME) ❶
@Target(ElementType.METHOD.METHOD)
public interface ToLog {
}
