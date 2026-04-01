package com.hancu.student.learning.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication(scanBasePackages = {"com.hancu.student.learning.rest", "com.hancu.student.learning.biz", "com.hancu.student.learning.common"})
@MapperScan("com.hancu.student.learning.biz.mapper")
public class StudentLearningApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentLearningApplication.class, args);
    }
}
