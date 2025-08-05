/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   UsersService.java                                  :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/15 15:12:06 by Younes            #+#    #+#             */
/*   Updated: 2025/07/15 15:12:46 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.services;

import fr.school42.cinema.models.User;

public interface UsersService {
    
    void signUp(String firstName, String lastName, String phone, String password);
    User signIn(String phone, String password);
}
