/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   ApplicationConfig.java                             :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/14 12:26:37 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 18:40:44 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.config;

import java.io.IOException;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.zaxxer.hikari.HikariDataSource;
import fr.school42.cinema.repositories.FileInfoRepository;
import fr.school42.cinema.repositories.FileInfoRepositoryImpl;
import fr.school42.cinema.repositories.LoginEventRepository;
import fr.school42.cinema.repositories.LoginEventRepositoryImpl;
import fr.school42.cinema.repositories.UsersRepository;
import fr.school42.cinema.repositories.UsersRepositoryImpl;
import fr.school42.cinema.services.FileInfoService;
import fr.school42.cinema.services.FileInfoServiceImpl;
import fr.school42.cinema.services.LoginEventService;
import fr.school42.cinema.services.LoginEventServiceImpl;
import fr.school42.cinema.services.UsersService;
import fr.school42.cinema.services.UsersServiceImpl;

@Configuration
@PropertySource("classpath:application.properties")
public class ApplicationConfig {

    @Value("${jdbc.url}")
    private String jdbcUrl;

    @Value("${jdbc.username}")
    private String jdbcUsername;

    @Value("${jdbc.password}")
    private String jdbcPassword;

    @Value("${jdbc.driver}")
    private String jdbcDriver;
    
    @Bean
    public DataSource database() {
        HikariDataSource dataSource = new HikariDataSource();
        dataSource.setJdbcUrl(jdbcUrl);
        dataSource.setUsername(jdbcUsername);
        dataSource.setPassword(jdbcPassword);
        dataSource.setDriverClassName(jdbcDriver);
        return dataSource;
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) throws IOException {
        return new JdbcTemplate(dataSource);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UsersRepository usersRepository(JdbcTemplate jdbcTemplate) throws IOException {
        return new UsersRepositoryImpl(jdbcTemplate);
    }

    @Bean
    public UsersService usersService(UsersRepository usersRepository, PasswordEncoder passwordEncoder) throws IOException {
        return new UsersServiceImpl(usersRepository, passwordEncoder);
    }

    @Bean
    public LoginEventRepository loginEventRepository(JdbcTemplate jdbcTemplate) {
        return new LoginEventRepositoryImpl(jdbcTemplate);
    }

    @Bean
    public LoginEventService loginEventService(LoginEventRepository loginEventRepository) {
        return new LoginEventServiceImpl(loginEventRepository);
    }

    @Bean
    public FileInfoRepository fileInfoRepository(JdbcTemplate jdbcTemplate) {
        return new FileInfoRepositoryImpl(jdbcTemplate);
    }

    @Bean
    public FileInfoService fileInfoService(FileInfoRepository fileInfoRepository) {
        return new FileInfoServiceImpl(fileInfoRepository);
    }
}
