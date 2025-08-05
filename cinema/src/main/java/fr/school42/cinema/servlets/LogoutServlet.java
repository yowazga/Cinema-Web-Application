/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   LogoutServlet.java                                 :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/15 17:15:58 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 14:58:32 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.servlets;

import java.io.IOException;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false); // Get session if it exists
        if (session != null) {
            session.invalidate(); // Destroys the session
        }
        resp.sendRedirect(req.getContextPath() + "/signIn");
    }
}
