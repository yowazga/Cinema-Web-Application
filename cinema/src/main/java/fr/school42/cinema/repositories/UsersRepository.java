/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   UsersRepository.java                               :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/14 11:17:13 by Younes            #+#    #+#             */
/*   Updated: 2025/07/15 15:40:33 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.repositories;

import java.util.Optional;

import fr.school42.cinema.models.User;

public interface UsersRepository {

    void save(User user);
    
    Optional<User> findByPhone(String phone);
}
