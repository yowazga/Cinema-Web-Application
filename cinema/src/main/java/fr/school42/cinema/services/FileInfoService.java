/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   FileInfoService.java                               :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/24 18:07:31 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 18:08:42 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.services;

import java.util.List;

import fr.school42.cinema.models.FileInfo;

public interface FileInfoService {

    void saveFileInfo(FileInfo fileInfo);
    
    List<FileInfo> getFilesByUserId(Long userId);
    
    FileInfo getFileByUniqueName(String uniqueFileName);

    void deleteFileByUniqueName(String uniqueFileName);
    
    void deleteFilesByUserId(Long userId);
}
