/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   FileInfoServiceImpl.java                           :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/24 18:08:55 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 18:17:46 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.services;

import java.util.List;
import fr.school42.cinema.models.FileInfo;
import fr.school42.cinema.repositories.FileInfoRepository;

public class FileInfoServiceImpl implements FileInfoService {

    private final FileInfoRepository fileInfoRepository;

    public FileInfoServiceImpl(FileInfoRepository fileInfoRepository) {
        this.fileInfoRepository = fileInfoRepository;
    }

    @Override
    public void saveFileInfo(FileInfo fileInfo) {
        if (fileInfo == null) {
            throw new IllegalArgumentException("FileInfo cannot be null");
        }
        if (fileInfo.getUniqueFileName() == null || fileInfo.getUniqueFileName().isEmpty()) {
            throw new IllegalArgumentException("Unique file name cannot be null or empty");
        }
        if (fileInfo.getUserId() == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        
        fileInfoRepository.save(fileInfo);
    }

    @Override
    public List<FileInfo> getFilesByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        
        return fileInfoRepository.findByUserId(userId);
    }

    @Override
    public FileInfo getFileByUniqueName(String uniqueFileName) {
        if (uniqueFileName == null || uniqueFileName.isEmpty()) {
            throw new IllegalArgumentException("Unique file name cannot be null or empty");
        }
        
        return fileInfoRepository.findByUniqueFileName(uniqueFileName);
    }

    @Override
    public void deleteFileByUniqueName(String uniqueFileName) {
        if (uniqueFileName == null || uniqueFileName.isEmpty()) {
            throw new IllegalArgumentException("Unique file name cannot be null or empty");
        }
        
        fileInfoRepository.deleteByUniqueFileName(uniqueFileName);
    }

    @Override
    public void deleteFilesByUserId(Long userId) {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        
        fileInfoRepository.deleteByUserId(userId);
    }

}
