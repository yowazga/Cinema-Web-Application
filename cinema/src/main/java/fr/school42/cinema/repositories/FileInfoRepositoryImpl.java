/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   FileInfoRepositoryImpl.java                        :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/14 12:53:25 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 16:11:09 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.repositories;

import fr.school42.cinema.models.FileInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import java.util.List;

public class FileInfoRepositoryImpl implements FileInfoRepository {
    
    private final JdbcTemplate jdbcTemplate;
    
    public FileInfoRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    
    private RowMapper<FileInfo> fileInfoRowMapper = (rs, rowNum) -> {
        FileInfo fileInfo = new FileInfo();
        fileInfo.setId(rs.getLong("id"));
        fileInfo.setUniqueFileName(rs.getString("unique_file_name"));
        fileInfo.setOriginalFileName(rs.getString("original_file_name"));
        fileInfo.setMimeType(rs.getString("mime_type"));
        fileInfo.setSize(rs.getLong("size"));
        fileInfo.setUploadDate(rs.getTimestamp("upload_date"));
        fileInfo.setUserId(rs.getLong("user_id"));
        return fileInfo;
    };
    
    @Override
    public void save(FileInfo fileInfo) {
        String sql = "INSERT INTO file_info (unique_file_name, original_file_name, mime_type, size, upload_date, user_id) VALUES (?, ?, ?, ?, ?, ?)";
        
        jdbcTemplate.update(sql,
            fileInfo.getUniqueFileName(),
            fileInfo.getOriginalFileName(),
            fileInfo.getMimeType(),
            fileInfo.getSize(),
            new java.sql.Timestamp(fileInfo.getUploadDate().getTime()),
            fileInfo.getUserId()
        );
    }
    
    @Override
    public List<FileInfo> findByUserId(Long userId) {
        String sql = "SELECT * FROM file_info WHERE user_id = ? ORDER BY upload_date DESC";
        return jdbcTemplate.query(sql, fileInfoRowMapper, userId);
    }
    
    @Override
    public FileInfo findByUniqueFileName(String uniqueFileName) {
        String sql = "SELECT * FROM file_info WHERE unique_file_name = ?";
        List<FileInfo> results = jdbcTemplate.query(sql, fileInfoRowMapper, uniqueFileName);
        return results.isEmpty() ? null : results.get(0);
    }
    
    @Override
    public void deleteByUniqueFileName(String uniqueFileName) {
        String sql = "DELETE FROM file_info WHERE unique_file_name = ?";
        jdbcTemplate.update(sql, uniqueFileName);
    }
    
    @Override
    public void deleteByUserId(Long userId) {
        String sql = "DELETE FROM file_info WHERE user_id = ?";
        jdbcTemplate.update(sql, userId);
    }
} 