/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   AuthFilter.java                                    :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/20 16:19:04 by Younes            #+#    #+#             */
/*   Updated: 2025/07/22 11:43:44 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.filters;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String path = req.getRequestURI();
        HttpSession session = req.getSession(false);
        boolean loggedIn = (session != null && session.getAttribute("user") != null);

        // Protected resource
        if (path.endsWith("/profile") || path.endsWith("profile.jsp")) {
            if (!loggedIn) {
                res.sendError(HttpServletResponse.SC_FORBIDDEN); // 403
                return;
            }
        }

        // If logged in and trying to access login/signup, redirect to profile
        if (loggedIn && (path.endsWith("/signIn") || path.endsWith("/signUp"))) {
            res.sendRedirect(req.getContextPath() + "/jsp/profile.jsp");
            return;
        }

        // Allow everything else
        chain.doFilter(request, response);
    }
}
