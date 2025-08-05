/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   LoginEventServiceImpl.java                         :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/22 12:36:24 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 18:52:59 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.services;

import java.sql.Timestamp;
import java.util.List;
import fr.school42.cinema.models.LoginEvent;
import fr.school42.cinema.models.User;
import fr.school42.cinema.repositories.LoginEventRepository;

public class LoginEventServiceImpl implements LoginEventService {

    private final LoginEventRepository loginEventRepository;

    public LoginEventServiceImpl(LoginEventRepository loginEventRepository) {
        this.loginEventRepository = loginEventRepository;
    }

    @Override
    public void logEvent(User user, String ipAddress) {
        
        LoginEvent event = new LoginEvent();

        event.setUserId(user.getId());
        event.setIpAddress(ipAddress);
        event.setLoginTime(new Timestamp(System.currentTimeMillis()));

        loginEventRepository.save(event);
    }

    @Override
    public List<LoginEvent> getEvents(User user) {
        
        return loginEventRepository.findByUserId(user);
    }
}
