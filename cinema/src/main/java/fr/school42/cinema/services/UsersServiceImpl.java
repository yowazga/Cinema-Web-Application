/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   UsersServiceImpl.java                              :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/15 15:13:01 by Younes            #+#    #+#             */
/*   Updated: 2025/07/15 18:15:07 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.services;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;

import fr.school42.cinema.models.User;
import fr.school42.cinema.repositories.UsersRepository;

public class UsersServiceImpl implements UsersService {

    private UsersRepository usersRepository;
    private PasswordEncoder passwordEncoder;

    public UsersServiceImpl(UsersRepository usersRepository, PasswordEncoder passwordEncoder) {
        
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void signUp(String firstName, String lastName, String phone, String password) {
        
        if (usersRepository.findByPhone(phone).isPresent()) {
            throw new IllegalArgumentException("Phone already registered");
        }
        String hashed = passwordEncoder.encode(password);

        User user = new User(firstName, lastName, phone, hashed);
        
        usersRepository.save(user);
    }

    @Override
    public User signIn(String phone, String password) {
        
        Optional<User> optionalUser = usersRepository.findByPhone(phone);
        
        if (!optionalUser.isPresent()) {
            throw new IllegalArgumentException("Invalid phone or password");
        }

        User user = optionalUser.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid phone or password");
        }

        return user;
    }

}
