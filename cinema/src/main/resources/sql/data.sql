-- Insert users
INSERT INTO users (id, first_name, last_name, phone, password) VALUES
(1, 'John', 'Doe', '+1234567890', '$2a$10$hashedpassword123'),
(2, 'Jane', 'Smith', '+1987654321', '$2a$10$hashedpassword456'),
(3, 'Bob', 'Johnson', '+1122334455', '$2a$10$hashedpassword789');

-- Insert login events
INSERT INTO login_events (id, user_id, ip_address, login_time) VALUES
(1, 1, '0:0:0:0:0:0:0:1', '2024-01-15 10:30:00'),
(2, 1, '0:0:0:0:0:0:0:1', '2024-01-16 14:45:00'),
(3, 2, '192.168.1.100', '2024-01-17 09:15:00');

-- Insert file info
INSERT INTO file_info (id, unique_file_name, original_file_name, mime_type, size, upload_date, user_id) VALUES
(1, 'e4b8f8c2-1234-5678-90ab-cdef12345678.jpg', 'vacation-photo.jpg', 'image/jpeg', 2048576, '2024-01-15 11:00:00', 1),
(2, 'a1b2c3d4-5678-90ef-1234-567890abcdef.png', 'profile-picture.png', 'image/png', 1048576, '2024-01-16 15:30:00', 1),
(3, 'f9e8d7c6-5432-10ba-9876-543210fedcba.pdf', 'document.pdf', 'application/pdf', 512000, '2024-01-17 16:45:00', 2);