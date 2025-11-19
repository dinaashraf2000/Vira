package com.example.dealerinventory.config;

import com.example.dealerinventory.interceptor.TenantInterceptor;
import lombok.AllArgsConstructor;
import org.hibernate.EmptyInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@AllArgsConstructor
public class JpaConfig {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private TenantInterceptor tenantInterceptor; // حقن مُعترض Hibernate

    // ✅ دالة التكوين التي تربط الـ Interceptor بـ Hibernate
    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource);

        // يجب أن يتطابق هذا مع موقع كياناتك (Entities)
        em.setPackagesToScan("com.example.dealerinventory.entity");

        JpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);

        Properties properties = new Properties();
        // 🔑 هذا هو الإعداد الأهم: تحديد مُعترض Hibernate
        // يجب استخدام اسم الفئة الكامل لـ TenantInterceptor
        properties.setProperty("hibernate.session_factory.interceptor",
                "com.example.dealerinventory.interceptor.TenantInterceptor");

        // بدلاً من استخدام الاسم الكامل (الطريقة القديمة)، يفضل استخدام الإعداد الـ Bean:
        em.getJpaPropertyMap().put("hibernate.session_factory.interceptor", tenantInterceptor);

        em.setJpaProperties(properties);

        return em;
    }
}