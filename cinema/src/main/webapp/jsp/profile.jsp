<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="fr.school42.cinema.models.User" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    User user = (User) session.getAttribute("user");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Profile - Cinema</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/profile.css">
    <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@300;400;500&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="profile-wrapper">
        <div class="profile-card">
            <div class="profile-header">
                <div class="avatar-section">
                    <form id="uploadForm" action="${pageContext.request.contextPath}/images" method="post" enctype="multipart/form-data">
                        <div class="avatar-container">
                            <label for="fileInput" class="avatar-upload-label">
                                <img id="imagePreview" src="${pageContext.request.contextPath}/images/placeholder.png" 
                                     alt="Profile picture" class="avatar-image">
                                <span class="avatar-edit-icon"><i class="fas fa-camera"></i></span>
                            </label>
                            <input type="file" id="fileInput" name="avatar" accept="image/*" required>
                        </div>
                        <div class="form-actions">
                            <button type="submit" class="upload-button">Upload Avatar</button>
                            <a href="${pageContext.request.contextPath}/logout" class="signout-button">
                                <i class="fas fa-sign-out-alt"></i> Sign Out
                            </a>
                        </div>
                    </form>
                </div>
                
                <div class="user-info">
                    <h1 class="user-name">${user.getFirstName()} ${user.getLastName()}</h1>
                    <p class="user-phone"><i class="fas fa-phone"></i> ${user.getPhone()}</p>
                    
                    <div class="login-history">
                        <h3><i class="fas fa-history"></i> Login History</h3>
                        <table>
                            <thead>
                                <tr>
                                    <th>Date</th>
                                    <th>Time</th>
                                    <th>IP Address</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="event" items="${loginEvents}">
                                    <tr>
                                        <td>${event.logInDate}</td>
                                        <td>${event.loginHour}</td>
                                        <td>${event.ipAddress}</td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
            
            <div class="files-section">
                <h3><i class="fas fa-file-upload"></i> Uploaded Files</h3>
                <table class="files-table">
                    <thead>
                        <tr>
                            <th>File name</th>
                            <th>Size</th>
                            <th>MIME</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="file" items="${uploadedFiles}">
                            <tr>
                                <td>
                                    <a href="${pageContext.request.contextPath}/images/${file.uniqueFileName}" target="_blank">
                                        <i class="fas fa-file"></i> ${file.originalFileName}
                                    </a>
                                </td>
                                <td>${file.sizeFormatted}</td>
                                <td>${file.mimeType}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
    
    <script>
    document.getElementById('fileInput').addEventListener('change', function(e) {
        const file = e.target.files[0];
        if (file) {
            const reader = new FileReader();
            reader.onload = function(event) {
                document.getElementById('imagePreview').src = event.target.result;
            };
            reader.readAsDataURL(file);
        }
    });
    </script>
</body>
</html>