/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   LoginEventRepository.java                          :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/22 12:14:47 by Younes            #+#    #+#             */
/*   Updated: 2025/07/22 12:49:22 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.repositories;

import java.util.List;

import fr.school42.cinema.models.LoginEvent;
import fr.school42.cinema.models.User;

public interface LoginEventRepository {
    
    void save(LoginEvent event);
    
    List<LoginEvent> findByUserId(User user);
}
