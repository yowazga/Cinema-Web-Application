# Cinema Web Application

A Java-based web application for user authentication and image management, built with Servlets, JSP, and PostgreSQL.

## 🎯 Project Overview

This is a web application that provides user registration, authentication, and image upload/management functionality. The application follows the MVC (Model-View-Controller) pattern and uses modern Java web technologies.

## ✨ Features

- **User Authentication**: Sign up and sign in functionality with secure password hashing
- **Profile Management**: User profile viewing and management
- **Image Upload**: Upload and store images with metadata
- **Image Display**: View uploaded images with proper MIME type handling
- **Session Management**: Secure session handling with authentication filters
- **Database Integration**: PostgreSQL database with proper schema design
- **Security**: BCrypt password hashing and authentication filtering

## 🏗️ Architecture

### Technology Stack
- **Backend**: Java Servlets, JSP
- **Database**: PostgreSQL
- **Connection Pool**: HikariCP
- **Password Hashing**: BCrypt
- **Build Tool**: Maven
- **Server**: Apache Tomcat 10+

### Project Structure
```
cinema/
├── src/main/
│   ├── java/fr/school42/cinema/
│   │   ├── config/          # Application configuration
│   │   ├── filters/         # Authentication filters
│   │   ├── listeners/       # Application lifecycle listeners
│   │   ├── models/          # Data models
│   │   ├── repositories/    # Data access layer
│   │   ├── services/        # Business logic layer
│   │   └── servlets/        # HTTP request handlers
│   ├── resources/
│   │   ├── application.properties  # Database configuration
│   │   └── sql/            # Database schema and data
│   └── webapp/
│       ├── css/            # Stylesheets
│       ├── html/           # Static HTML pages
│       ├── jsp/            # JSP templates
│       └── WEB-INF/        # Web application configuration
```

## 🚀 Getting Started

### Prerequisites

- **Java 8** or higher
- **Apache Tomcat 10+**
- **PostgreSQL** database
- **Maven** (for building)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd "First Web Application"
   ```

2. **Set up PostgreSQL Database**
   ```sql
   -- Create database
   CREATE DATABASE database;
   
   -- Run the schema.sql file to create tables
   -- Located at: cinema/src/main/resources/sql/schema.sql
   ```

3. **Configure Database Connection**
   
   Edit `cinema/src/main/resources/application.properties`:
   ```properties
   jdbc.url=jdbc:postgresql://localhost:5432/database
   jdbc.username=your_username
   jdbc.password=your_password
   jdbc.driver=org.postgresql.Driver
   
   storage.path=/path/to/your/images/directory
   ```

4. **Build the Project**
   ```bash
   cd cinema
   mvn clean package
   ```

5. **Deploy to Tomcat**
   - Copy the generated `cinema.war` file from `target/` to your Tomcat `webapps/` directory
   - Start Tomcat server
   - Access the application at `http://localhost:8080/cinema`

## 📋 Database Schema

### Users Table
- `id`: Primary key (SERIAL)
- `first_name`: User's first name
- `last_name`: User's last name
- `phone`: Phone number (optional)
- `password`: Hashed password using BCrypt

### Login Events Table
- `id`: Primary key (SERIAL)
- `user_id`: Foreign key to users table
- `ip_address`: IP address of login
- `login_time`: Timestamp of login

### File Info Table
- `id`: Primary key (SERIAL)
- `unique_file_name`: Unique filename for storage
- `original_file_name`: Original uploaded filename
- `mime_type`: File MIME type
- `size`: File size in bytes
- `upload_date`: Upload timestamp
- `user_id`: Foreign key to users table

## 🔧 Configuration

### Application Properties
The application uses the following configuration in `application.properties`:

- **Database Configuration**: JDBC URL, username, password, and driver
- **Storage Path**: Directory for storing uploaded images

### Web Application Configuration
The `web.xml` file configures:
- Servlet mappings for all endpoints
- Authentication filter
- Application context listener

## 🛣️ API Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/signUp` | GET/POST | User registration |
| `/signIn` | GET/POST | User authentication |
| `/logout` | GET | User logout |
| `/profile` | GET | User profile page |
| `/images` | POST | Image upload |
| `/images/*` | GET | Image retrieval |

## 🔒 Security Features

- **Password Hashing**: BCrypt for secure password storage
- **Authentication Filter**: Protects routes requiring authentication
- **Session Management**: Secure session handling
- **Input Validation**: Server-side validation for user inputs

## 📁 File Management

- Images are stored with unique filenames to prevent conflicts
- Original filenames and metadata are preserved in the database
- Proper MIME type handling for image display
- File size tracking and upload date logging

## 🧪 Testing

To test the application:

1. Start the application on Tomcat
2. Navigate to `http://localhost:8080/cinema`
3. Create a new account using the sign-up form
4. Sign in with your credentials
5. Upload images and view your profile

## 📦 Dependencies

### Core Dependencies
- **Jakarta Servlet API**: Web application framework
- **JSTL**: JSP Standard Tag Library
- **PostgreSQL JDBC**: Database connectivity
- **Spring JDBC**: Database abstraction layer
- **HikariCP**: Connection pooling
- **BCrypt**: Password hashing
- **Spring Security Core**: Security utilities

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## 📄 License

This project is part of the 42 School curriculum.

## 👨‍💻 Author

Created as part of the 42 School web development curriculum.

---

**Note**: This application is designed for educational purposes and demonstrates modern Java web development practices using Servlets, JSP, and PostgreSQL. 