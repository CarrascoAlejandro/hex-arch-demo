-- Initialize the orders database with proper settings
USE orders_db;

-- Set character set and collation for better Unicode support
ALTER DATABASE orders_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Create additional user for application (if needed)
-- The orders_app user is already created by Docker environment variables
-- This script can be used for additional setup

-- Grant necessary privileges
GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, DROP, INDEX, ALTER ON orders_db.* TO 'orders_app'@'%';
FLUSH PRIVILEGES;

-- Show databases and users for verification
SELECT 'Database initialization completed' as status;