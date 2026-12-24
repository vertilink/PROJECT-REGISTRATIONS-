//package com.studentproject.registration.config;
//
//import com.zaxxer.hikari.HikariDataSource;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import javax.sql.DataSource;
//import java.net.URI;
//import java.net.URLDecoder;
//import java.nio.charset.StandardCharsets;
//
//@Configuration
//public class DataSourceConfig {
//    @Bean
//    DataSource dataSource(
//            @Value("${DATABASE_URL:jdbc:postgresql://localhost:5432/student_registration}") String databaseUrl,
//            @Value("${DB_USERNAME:postgres}") String configuredUsername,
//            @Value("${DB_PASSWORD:postgres}") String configuredPassword) {
//
//        String jdbcUrl = databaseUrl;
//        String username = configuredUsername;
//        String password = configuredPassword;
//
//        // Render supplies postgres://... connection strings; JDBC requires jdbc:postgresql://...
//        if (databaseUrl.startsWith("postgres://") || databaseUrl.startsWith("postgresql://")) {
//            URI uri = URI.create(databaseUrl.replaceFirst("^postgres(ql)?://", "https://"));
//            jdbcUrl = "jdbc:postgresql://" + uri.getHost()
//                    + (uri.getPort() > 0 ? ":" + uri.getPort() : "")
//                    + uri.getPath()
//                    + (uri.getRawQuery() == null ? "" : "?" + uri.getRawQuery());
//
//            if (uri.getUserInfo() != null) {
//                String[] credentials = uri.getUserInfo().split(":", 2);
//                username = URLDecoder.decode(credentials[0], StandardCharsets.UTF_8);
//                if (credentials.length > 1) {
//                    password = URLDecoder.decode(credentials[1], StandardCharsets.UTF_8);
//                }
//            }
//        }
//
//        HikariDataSource dataSource = new HikariDataSource();
//        dataSource.setJdbcUrl(jdbcUrl);
//        dataSource.setUsername(username);
//        dataSource.setPassword(password);
//        dataSource.setDriverClassName("org.postgresql.Driver");
//        dataSource.setMaximumPoolSize(5);
//        return dataSource;
//    }
//}

/*
 * package com.studentproject.registration.config;
 * 
 * import com.zaxxer.hikari.HikariDataSource; import
 * org.springframework.beans.factory.annotation.Value; import
 * org.springframework.context.annotation.Bean; import
 * org.springframework.context.annotation.Configuration;
 * 
 * import javax.sql.DataSource; import java.net.URI; import java.net.URLDecoder;
 * import java.nio.charset.StandardCharsets;
 * 
 * @Configuration public class DataSourceConfig {
 * 
 * @Bean DataSource dataSource(
 * 
 * @Value(
 * "${DATABASE_URL:${spring.datasource.url:jdbc:mysql://localhost:3306/reg_data}}")
 * String databaseUrl,
 * 
 * @Value("${DB_USERNAME:${spring.datasource.username:root}}") String
 * configuredUsername,
 * 
 * @Value("${DB_PASSWORD:${spring.datasource.password:root}}") String
 * configuredPassword) {
 * 
 * String jdbcUrl = databaseUrl; String username = configuredUsername; String
 * password = configuredPassword; String driverClassName;
 * 
 * // Render supplies postgres:// or postgresql:// connection strings if
 * (databaseUrl.startsWith("postgres://") ||
 * databaseUrl.startsWith("postgresql://")) { URI uri =
 * URI.create(databaseUrl.replaceFirst("^postgres(ql)?://", "https://"));
 * jdbcUrl = "jdbc:postgresql://" + uri.getHost() + (uri.getPort() > 0 ? ":" +
 * uri.getPort() : "") + uri.getPath() + (uri.getRawQuery() == null ? "" : "?" +
 * uri.getRawQuery());
 * 
 * if (uri.getUserInfo() != null) { String[] credentials =
 * uri.getUserInfo().split(":", 2); username = URLDecoder.decode(credentials[0],
 * StandardCharsets.UTF_8); if (credentials.length > 1) { password =
 * URLDecoder.decode(credentials[1], StandardCharsets.UTF_8); } }
 * driverClassName = "org.postgresql.Driver"; } else if
 * (databaseUrl.startsWith("jdbc:postgresql:")) { driverClassName =
 * "org.postgresql.Driver"; } else { driverClassName =
 * "com.mysql.cj.jdbc.Driver"; }
 * 
 * HikariDataSource dataSource = new HikariDataSource();
 * dataSource.setJdbcUrl(jdbcUrl); dataSource.setUsername(username);
 * dataSource.setPassword(password);
 * dataSource.setDriverClassName(driverClassName);
 * dataSource.setMaximumPoolSize(5); return dataSource; } }
 */



//package com.studentproject.registration.config;
//
//import com.zaxxer.hikari.HikariDataSource;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import javax.sql.DataSource;
//import java.net.URI;
//import java.net.URLDecoder;
//import java.nio.charset.StandardCharsets;
//
//@Configuration
//public class DataSourceConfig {
//
//    @Bean
//    public DataSource dataSource(
//
//            @Value("${DATABASE_URL:${spring.datasource.url:jdbc:mysql://localhost:3306/reg_data}}")
//            String databaseUrl,
//
//            @Value("${DB_USERNAME:${spring.datasource.username:root}}")
//            String configuredUsername,
//
//            @Value("${DB_PASSWORD:${spring.datasource.password:root}}")
//            String configuredPassword) {
//
//        String jdbcUrl = databaseUrl;
//        String username = configuredUsername;
//        String password = configuredPassword;
//        String driverClassName;
//
//        // Render PostgreSQL URL support
//        if (databaseUrl.startsWith("postgres://")
//                || databaseUrl.startsWith("postgresql://")) {
//
//            URI uri = URI.create(
//                    databaseUrl.replaceFirst(
//                            "^postgres(ql)?://", "https://"));
//
//            jdbcUrl = "jdbc:postgresql://" + uri.getHost()
//                    + (uri.getPort() > 0 ? ":" + uri.getPort() : "")
//                    + uri.getRawPath();
//
//            String query = uri.getRawQuery();
//
//            if (query == null || !query.matches(".*(?:^|&)sslmode=.*")) {
//                query = (query == null || query.isEmpty())
//                        ? "sslmode=require"
//                        : query + "&sslmode=require";
//            }
//
//            if (query != null && !query.isEmpty()) {
//                jdbcUrl += "?" + query;
//            }
//
//            // Extract credentials from the PostgreSQL URL
//            if (uri.getRawUserInfo() != null) {
//
//                String[] credentials = uri.getRawUserInfo().split(":", 2);
//
//                username = decode(credentials[0]);
//
//                if (credentials.length > 1) {
//                    password = decode(credentials[1]);
//                }
//            }
//
//            driverClassName = "org.postgresql.Driver";
//
//        } else if (databaseUrl.startsWith("jdbc:postgresql:")) {
//
//            jdbcUrl = databaseUrl;
//            driverClassName = "org.postgresql.Driver";
//
//        } else {
//
//            jdbcUrl = databaseUrl;
//            driverClassName = "com.mysql.cj.jdbc.Driver";
//        }
//
//        HikariDataSource dataSource = new HikariDataSource();
//
//        dataSource.setJdbcUrl(jdbcUrl);
//        dataSource.setUsername(username);
//        dataSource.setPassword(password);
//        dataSource.setDriverClassName(driverClassName);
//
//        dataSource.setMaximumPoolSize(5);
//        dataSource.setMinimumIdle(1);
//        dataSource.setConnectionTimeout(30000);
//        dataSource.setIdleTimeout(600000);
//        dataSource.setMaxLifetime(1800000);
//
//        return dataSource;
//    }
//
//    private String decode(String value) {
//        return URLDecoder.decode(
//                value.replace("+", "%2B"),
//                StandardCharsets.UTF_8);
//    }
//}


package com.studentproject.registration.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

@Configuration
public class DataSourceConfig {

    @Bean
    public DataSource dataSource(
            @Value("${DATABASE_URL}") String databaseUrl) {

        if (databaseUrl == null || databaseUrl.isBlank()) {
            throw new IllegalStateException(
                    "DATABASE_URL is missing. Configure it in Render."
            );
        }

        String jdbcUrl;
        String username;
        String password;

        if (databaseUrl.startsWith("postgres://")
                || databaseUrl.startsWith("postgresql://")) {

            URI uri = URI.create(
                    databaseUrl.replaceFirst(
                            "^postgres(ql)?://", "https://"
                    )
            );

            if (uri.getHost() == null || uri.getRawUserInfo() == null) {
                throw new IllegalArgumentException(
                        "Invalid PostgreSQL DATABASE_URL"
                );
            }

            String[] credentials =
                    uri.getRawUserInfo().split(":", 2);

            if (credentials.length != 2) {
                throw new IllegalArgumentException(
                        "DATABASE_URL must contain username and password"
                );
            }

            username = decode(credentials[0]);
            password = decode(credentials[1]);

            jdbcUrl = "jdbc:postgresql://"
                    + uri.getHost()
                    + (uri.getPort() > 0
                        ? ":" + uri.getPort()
                        : ":5432")
                    + uri.getRawPath();

            String query = uri.getRawQuery();

            if (query == null || query.isBlank()) {
                query = "sslmode=require";
            } else if (!query.matches(
                    "(?i)(^|.*&)sslmode=.*")) {
                query += "&sslmode=require";
            }

            jdbcUrl += "?" + query;

        } else {
            throw new IllegalArgumentException(
                    "DATABASE_URL must start with postgres:// "
                    + "or postgresql://"
            );
        }

        HikariDataSource dataSource = new HikariDataSource();

        dataSource.setJdbcUrl(jdbcUrl);
        dataSource.setUsername(username);
        dataSource.setPassword(password);

        dataSource.setDriverClassName(
                "org.postgresql.Driver"
        );

        // Connection pool settings
        dataSource.setMaximumPoolSize(5);
        dataSource.setMinimumIdle(1);

        dataSource.setConnectionTimeout(30000);
        dataSource.setIdleTimeout(600000);
        dataSource.setMaxLifetime(1800000);

        dataSource.setPoolName("StudentRegistrationPool");

        return dataSource;
    }

    private String decode(String value) {
        return URLDecoder.decode(
                value.replace("+", "%2B"),
                StandardCharsets.UTF_8
        );
    }
}

