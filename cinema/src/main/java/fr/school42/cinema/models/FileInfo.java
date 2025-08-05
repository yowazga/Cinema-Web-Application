/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   FileInfo.java                                      :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/14 12:53:25 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 16:07:34 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.models;

import java.util.Date;

public class FileInfo {
    private Long id;
    private String uniqueFileName;
    private String originalFileName;
    private String mimeType;
    private long size;
    private Date uploadDate;
    private Long userId; // Foreign key to User

    // Constructors
    public FileInfo() {}

    public FileInfo(String uniqueFileName, String originalFileName, String mimeType, long size, Long userId) {
        this.uniqueFileName = uniqueFileName;
        this.originalFileName = originalFileName;
        this.mimeType = mimeType;
        this.size = size;
        this.userId = userId;
        this.uploadDate = new Date();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUniqueFileName() {
        return uniqueFileName;
    }

    public void setUniqueFileName(String uniqueFileName) {
        this.uniqueFileName = uniqueFileName;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName) {
        this.originalFileName = originalFileName;
    }

    public String getMimeType() {
        return mimeType;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public Date getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(Date uploadDate) {
        this.uploadDate = uploadDate;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    // Helper method to format file size
    public String getSizeFormatted() {
        String[] units = {"B", "KB", "MB", "GB", "TB"};
        int unitIndex = 0;
        double bytes = size;
    
        while (bytes >= 1024 && unitIndex < units.length - 1) {
            bytes /= 1024;
            unitIndex++;
        }
    
        return String.format("%.1f %s", bytes, units[unitIndex]);
    }
} 