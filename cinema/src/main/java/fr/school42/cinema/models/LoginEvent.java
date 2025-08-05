/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   LoginEvent.java                                    :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/22 12:04:01 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 18:50:06 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.models;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;

public class LoginEvent {
    private Long id;
    private Long userId;
    private String ipAddress;
    private Timestamp loginTime;
    
    public LoginEvent() {
    }

    public LoginEvent(Long userId, String ipAddress, Timestamp loginTime) {
        this.userId = userId;
        this.ipAddress = ipAddress;
        this.loginTime = loginTime;
    }

    public LoginEvent(Long id, Long userId, String ipAddress, Timestamp loginTime) {
        this.id = id;
        this.userId = userId;
        this.ipAddress = ipAddress;
        this.loginTime = loginTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public Timestamp getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(Timestamp loginTime) {
        this.loginTime = loginTime;
    }

    public String getLogInDate() {
        
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyy");

        return dateFormat.format(loginTime);
    }
    
    public String getLoginHour() {
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
        
        return timeFormat.format(loginTime);
    }

    @Override
    public String toString() {
        return "LoginEvent [id=" + id + ", userId=" + userId + ", ipAddress=" + ipAddress + ", loginTime=" + loginTime
                + "]";
    }
}
