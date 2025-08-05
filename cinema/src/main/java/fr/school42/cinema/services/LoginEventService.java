/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   LoginEventService.java                             :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/22 12:34:39 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 18:53:08 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.services;

import java.util.List;
import fr.school42.cinema.models.LoginEvent;
import fr.school42.cinema.models.User;

public interface LoginEventService {

    void logEvent(User user, String ipAddress);
    
    List<LoginEvent> getEvents(User user);
}
