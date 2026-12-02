package com.jfc.rdb.cht.config;

import java.util.HashMap;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

/**
 * CHT（智慧電錶 MQTT 原始資料，192.168.10.33）唯讀資料源。
 * 僅 SELECT，不建表、不改結構 — hbm2ddl.auto=none；帳密未到位前 initialization-fail-timeout=-1
 * 讓連線池延後到真正查詢時才失敗，不阻擋應用程式啟動。
 */
@Configuration
@Profile("!ext") // 外網精簡實例不做能源／機台監控，不需要 CHT 連線
@EnableTransactionManagement
@EnableJpaRepositories(
        entityManagerFactoryRef = "chtEntityManagerFactory",
        transactionManagerRef = "chtTransactionManager",
        basePackages = {"com.jfc.rdb.cht.repository"})
public class CHTDatasourceConfiguration {

    @Bean(name = "chtProperties")
    @ConfigurationProperties("spring.datasource.cht")
    DataSourceProperties dataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean(name = "chtDatasource")
    @ConfigurationProperties(prefix = "spring.datasource.cht")
    DataSource datasource(@Qualifier("chtProperties") DataSourceProperties properties) {
        return properties.initializeDataSourceBuilder().build();
    }

    @Bean(name = "chtEntityManagerFactory")
    LocalContainerEntityManagerFactoryBean entityManagerFactoryBean(
            EntityManagerFactoryBuilder builder,
            @Qualifier("chtDatasource") DataSource dataSource) {
        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        properties.put("hibernate.physical_naming_strategy",
                "org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl");

        // CHT 為外部唯讀資料源，絕對不可建表／改結構
        properties.put("hibernate.hbm2ddl.auto", "none");

        return builder
                .dataSource(dataSource)
                .packages("com.jfc.rdb.cht.entity")
                .persistenceUnit("cht")
                .properties(properties)
                .build();
    }

    @Bean(name = "chtTransactionManager")
    PlatformTransactionManager transactionManager(
            @Qualifier("chtEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
