/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   SignInServlet.java                                 :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/15 16:48:42 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 19:12:59 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.servlets;

import java.io.IOException;
import java.util.List;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import fr.school42.cinema.models.FileInfo;
import fr.school42.cinema.models.LoginEvent;
import fr.school42.cinema.models.User;
import fr.school42.cinema.services.FileInfoService;
import fr.school42.cinema.services.LoginEventService;
import fr.school42.cinema.services.UsersService;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class SignInServlet extends HttpServlet {

    private UsersService usersService;
    private LoginEventService loginEventService;
    private FileInfoService fileInfoService;
    private String uploadDir;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        ServletContext context = config.getServletContext();
        ApplicationContext springContext = (ApplicationContext) context.getAttribute("springContext");

        Environment env = springContext.getBean(Environment.class);
        
        this.uploadDir  = env.getProperty("storage.path");
        if (uploadDir == null || uploadDir.isEmpty()) {
            throw new ServletException("Missing 'storage.path' in application.properties");
        }
        
        this.usersService = springContext.getBean(UsersService.class);
        this.loginEventService = springContext.getBean(LoginEventService.class);
        this.fileInfoService = springContext.getBean(FileInfoService.class);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String phone = req.getParameter("phone");
        String password = req.getParameter("password");

        try {
            User user = usersService.signIn(phone, password);
            
            HttpSession session = req.getSession();
            session.setAttribute("user", user);

            String ipAddres = req.getRemoteAddr();
            loginEventService.logEvent(user, ipAddres);

            List<LoginEvent> events = loginEventService.getEvents(user);
            session.setAttribute("loginEvents", events);
    
    
            List<FileInfo> uploadedFiles = fileInfoService.getFilesByUserId(user.getId());
            session.setAttribute("uploadedFiles", uploadedFiles);

            
            // req.getRequestDispatcher("/jsp/profile.jsp").forward(req, resp);
            resp.sendRedirect(req.getContextPath() + "/jsp/profile.jsp");
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/html/signIn.html");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/html/signIn.html").forward(request, response);
    }

}
