/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   ImageUploadServlet.java                            :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: Younes <Younes@student.42.fr>              +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/07/22 16:11:23 by Younes            #+#    #+#             */
/*   Updated: 2025/07/24 18:24:42 by Younes           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

package fr.school42.cinema.servlets;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;
import org.springframework.context.ApplicationContext;
import org.springframework.core.env.Environment;
import fr.school42.cinema.models.FileInfo;
import fr.school42.cinema.models.User;
import fr.school42.cinema.services.FileInfoService;

@MultipartConfig
public class ImageUploadServlet extends HttpServlet {

    private FileInfoService fileInfoService;
    private String uploadDir;

    @Override
    public void init() throws ServletException {
        
        ServletContext context = getServletContext();
        ApplicationContext springContext = (ApplicationContext) context.getAttribute("springContext");

        Environment env = springContext.getBean(Environment.class);

        this.uploadDir = env.getProperty("storage.path");
        if (uploadDir == null || uploadDir.isEmpty()) {
            throw new ServletException("Missing 'storage.path' in application.properties");
        }
        this.fileInfoService = springContext.getBean(FileInfoService.class);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        Part filePart = req.getPart("avatar");
        
        if (filePart != null && filePart.getSize() > 0) {
            
            String submittedFileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

            String extension = "";
            int dotIndex = submittedFileName.lastIndexOf(".");
            if (dotIndex != -1) {
                extension = submittedFileName.substring(dotIndex);
            }

            String uniqueFileName = UUID.randomUUID() + extension;

            File uploads = new File(uploadDir);
            if (!uploads.exists()) {
                uploads.mkdirs();
            }

            HttpSession session = req.getSession(false);
            User user = (User) session.getAttribute("user");

            File file = new File(uploads, uniqueFileName);
            
            try (InputStream input = filePart.getInputStream()) {
                Files.copy(input, file.toPath());
            }
            
            FileInfo fileInfo = new FileInfo(uniqueFileName, submittedFileName,
                            getServletContext().getMimeType(file.getName()),
                            file.length(),
                            user.getId());
            
            fileInfoService.saveFileInfo(fileInfo);
        }
        resp.sendRedirect(req.getContextPath() + "/profile");
    }

}
