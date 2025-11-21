package com.example.dealerinventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * التطبيق الرئيسي لنظام مخزون التجار.
 *
 * تم تحديث التعليقات التوضيحية لضمان أن Spring يعثر على جميع المكونات:
 * 1. @EntityScan: يوجه JPA/Hibernate للبحث عن الكيانات (@Entity) داخل حزمة entities.
 * 2. @EnableJpaRepositories: يوجه Spring Data للبحث عن المستودعات (Repositories) داخل حزمة repositories.
 */
@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.dealerinventory.repositories")
@EntityScan(basePackages = "com.example.dealerinventory.entities")
@ComponentScan(basePackages = "com.example.dealerinventory")
public class DealerInventoryApplication {

    public static void main(String[] args) {
        SpringApplication.run(DealerInventoryApplication.class, args);
    }
}