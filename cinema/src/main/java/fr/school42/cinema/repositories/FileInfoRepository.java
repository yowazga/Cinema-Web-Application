/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   FileInfoRepository.java                            :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/14 12:53:25 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 15:56:20 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.repositories;

import fr.school42.cinema.models.FileInfo;
import java.util.List;

public interface FileInfoRepository {
    void save(FileInfo fileInfo);
    List<FileInfo> findByUserId(Long userId);
    FileInfo findByUniqueFileName(String uniqueFileName);
    void deleteByUniqueFileName(String uniqueFileName);
    void deleteByUserId(Long userId);
} 