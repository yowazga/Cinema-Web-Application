/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   ProfileServlet.java                                :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/20 18:12:12 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 19:13:12 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.servlets;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import fr.school42.cinema.models.FileInfo;
import fr.school42.cinema.models.LoginEvent;
import fr.school42.cinema.models.User;
import fr.school42.cinema.services.FileInfoService;
import fr.school42.cinema.services.LoginEventService;

public class ProfileServlet extends HttpServlet  {

    private LoginEventService loginEventService;
    private FileInfoService fileInfoService;
    private String uploadDir;
    
    @Override
    public void init(ServletConfig config) throws ServletException {
        
        super.init(config);
        ApplicationContext context = (ApplicationContext) config.getServletContext().getAttribute("springContext");

        Environment env = context.getBean(Environment.class);
        
        this.uploadDir  = env.getProperty("storage.path");
        if (uploadDir == null || uploadDir.isEmpty()) {
            throw new ServletException("Missing 'storage.path' in application.properties");
        }
        getServletContext();

        this.loginEventService = context.getBean(LoginEventService.class);
        this.fileInfoService = context.getBean(FileInfoService.class);
    }
    
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        HttpSession session = req.getSession(false);
        User user = (User) session.getAttribute("user");

        List<LoginEvent> events = loginEventService.getEvents(user);
        session.setAttribute("loginEvents", events);

        List<FileInfo> userFiles = fileInfoService.getFilesByUserId(user.getId());
        session.setAttribute("uploadedFiles", userFiles);
        
        req.getRequestDispatcher("/jsp/profile.jsp").forward(req, resp);
    }
}
