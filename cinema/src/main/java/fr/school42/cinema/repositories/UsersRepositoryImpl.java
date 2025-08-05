/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   UsersRepositoryImpl.java                           :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/14 11:20:02 by Younes            #+#    #+#             */
/*   Updated: 2025/07/22 11:32:00 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.repositories;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import fr.school42.cinema.models.User;

public class UsersRepositoryImpl implements UsersRepository, RowMapper<User> {

    private final JdbcTemplate jdbcTemplate;

    public UsersRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    @Override
    public void save(User user) {
        String sql = "INSERT INTO users (first_name, last_name, phone, password) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, user.getFirstName(), user.getLastName(), user.getPhone(), user.getPassword());
    }

    @Override
    public Optional<User> findByPhone(String phone) {

        String sql = "SELECT * FROM users WHERE phone = ?";

        try {
            List<User>  users = jdbcTemplate.query(sql, this, phone);
            if (users.isEmpty()) {
                return Optional.empty();
            } else {
                return Optional.ofNullable(users.get(0));
            }
        } catch (EmptyResultDataAccessException e) {
            
            return Optional.empty();
        }
    }

    @Override
    public User mapRow(@SuppressWarnings("null") ResultSet rs, int rowNum) throws SQLException {
        
        return new User(
            rs.getLong("id"),
            rs.getString("first_name"),
            rs.getString("last_name"),
            rs.getString("phone"),
            rs.getString("password")
        );
    }

}
