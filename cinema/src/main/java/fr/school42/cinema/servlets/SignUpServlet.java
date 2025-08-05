/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   SignUpServlet.java                                 :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/09 19:48:19 by Younes            #+#    #+#             */
/*   Updated: 2025/07/22 11:43:44 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.servlets;

import java.io.IOException;
import org.springframework.context.ApplicationContext;
import fr.school42.cinema.services.UsersService;
import javax.servlet.*;
import javax.servlet.http.*;

public class SignUpServlet extends HttpServlet {

    private UsersService usersService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        
        super.init(config);
        
        ServletContext context = config.getServletContext();
        ApplicationContext springContext = (ApplicationContext) context.getAttribute("springContext");
        
        this.usersService = springContext.getBean(UsersService.class);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String phone = req.getParameter("phone");
        String password = req.getParameter("password");

        
        try {
            usersService.signUp(firstName, lastName, phone, password);
            resp.sendRedirect(req.getContextPath() + "/html/signIn.html");
        } catch (Exception e) {
            e.printStackTrace();
            resp.sendRedirect(req.getContextPath() + "/html/signUp.html");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/html/signUp.html").forward(request, response);
    }
}
