-- MySQL setup script for orders application
-- Run this with: mysql -u root -p < setup-mysql.sql

-- Create database (optional, as createDatabaseIfNotExist=true is set in application.yml)
CREATE DATABASE IF NOT EXISTS orders_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Create user for the application (optional, using root for simplicity)
-- CREATE USER IF NOT EXISTS 'orders_app'@'localhost' IDENTIFIED BY 'your_secure_password';
-- GRANT ALL PRIVILEGES ON orders_db.* TO 'orders_app'@'localhost';
-- FLUSH PRIVILEGES;

-- Show databases to verify creation
SHOW DATABASES;