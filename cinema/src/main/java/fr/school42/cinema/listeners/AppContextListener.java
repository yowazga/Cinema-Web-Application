/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   AppContextListener.java                            :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/14 12:53:25 by Younes            #+#    #+#             */
/*   Updated: 2025/07/22 11:43:44 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.listeners;

import javax.sql.DataSource;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.zaxxer.hikari.HikariDataSource;

import fr.school42.cinema.config.ApplicationConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        
        ApplicationContext springContext =
                    new AnnotationConfigApplicationContext(ApplicationConfig.class);
        
        ServletContext servletContext = sce.getServletContext();
        
        servletContext.setAttribute("springContext", springContext);

        System.out.println("[INFO] Spring context initialized and attached.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        ServletContext servletContext = sce.getServletContext();
        ApplicationContext springContext = (ApplicationContext) servletContext.getAttribute("springContext");

        if (springContext != null) {
            DataSource dataSource = springContext.getBean(DataSource.class);
            if (dataSource instanceof HikariDataSource) {
                ((HikariDataSource) dataSource).close();
                System.out.println("[INFO] HikariDataSource closed.");
            }
            // Optionally, close the Spring context itself if needed:
            if (springContext instanceof AnnotationConfigApplicationContext) {
                ((AnnotationConfigApplicationContext) springContext).close();
                System.out.println("[INFO] Spring context closed.");
            }
        }
    }

}
