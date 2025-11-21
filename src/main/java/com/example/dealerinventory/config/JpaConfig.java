package com.example.dealerinventory.config;

import com.example.dealerinventory.interceptor.TenantInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.orm.jpa.JpaVendorAdapter;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import javax.sql.DataSource;
import java.util.Properties;

@Configuration
public class JpaConfig {

    private final DataSource dataSource;
    private final TenantInterceptor tenantInterceptor;

    @Autowired
    public JpaConfig(DataSource dataSource, @Lazy TenantInterceptor tenantInterceptor) {
        this.dataSource = dataSource;
        this.tenantInterceptor = tenantInterceptor;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(dataSource);

        em.setPackagesToScan("com.example.dealerinventory.entities");

        JpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);

        Properties properties = new Properties();

        properties.setProperty("hibernate.current_session_context_class", "org.springframework.orm.hibernate5.SpringSessionContext");

        properties.put("hibernate.session_factory.interceptor", tenantInterceptor);

        em.setJpaProperties(properties);

        return em;
    }
}