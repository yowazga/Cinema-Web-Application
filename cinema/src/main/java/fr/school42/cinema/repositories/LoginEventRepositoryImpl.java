/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   LoginEventRepositoryImpl.java                      :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/22 12:17:47 by Younes            #+#    #+#             */
/*   Updated: 2025/07/22 12:49:29 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.repositories;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;

import fr.school42.cinema.models.LoginEvent;
import fr.school42.cinema.models.User;

public class LoginEventRepositoryImpl implements LoginEventRepository, RowMapper<LoginEvent> {

    private final JdbcTemplate jdbcTemplate;

    public LoginEventRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    @Override
    public void save(LoginEvent event) {
        
        String sql = "INSERT INTO login_events (user_id, ip_address, login_time) VALUES (?, ?, ?)";

        jdbcTemplate.update(sql, event.getUserId(), event.getIpAddress(), event.getLoginTime());
    }

    @Override
    public List<LoginEvent> findByUserId(User user) {

        String sql = "SELECT * FROM login_events WHERE user_id = ? ORDER BY login_time DESC";

        return jdbcTemplate.query(sql, this, user.getId());
        
    }
    @Override
    @Nullable
    public LoginEvent mapRow(@SuppressWarnings("null") ResultSet rs, int rowNum) throws SQLException {
        return new LoginEvent(rs.getLong("id"),
                    rs.getLong("user_id"),
                    rs.getString("ip_address"),
                    rs.getTimestamp("login_time"));
    }

}
