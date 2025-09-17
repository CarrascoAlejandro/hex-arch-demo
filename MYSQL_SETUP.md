# MySQL Database Setup for Hexagonal Orders Application

This application has been configured to use MySQL as the database provider instead of H2.

## Prerequisites

1. **Install MySQL Server**
   ```bash
   # Ubuntu/Debian
   sudo apt update
   sudo apt install mysql-server
   
   # macOS (using Homebrew)
   brew install mysql
   
   # Start MySQL service
   sudo systemctl start mysql  # Linux
   brew services start mysql   # macOS
   ```

2. **Secure MySQL Installation** (optional but recommended)
   ```bash
   sudo mysql_secure_installation
   ```

## Database Setup

### Option 1: Quick Setup (Development)
The application is configured with `createDatabaseIfNotExist=true`, so it will automatically create the database. Just ensure MySQL is running and use the default configuration:

- Database: `orders_db`
- Username: `root`
- Password: `root`

### Option 2: Manual Setup (Recommended for Production)

1. **Connect to MySQL as root:**
   ```bash
   mysql -u root -p
   ```

2. **Run the setup script:**
   ```bash
   mysql -u root -p < setup-mysql.sql
   ```

3. **Or manually create database and user:**
   ```sql
   CREATE DATABASE orders_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   CREATE USER 'orders_app'@'localhost' IDENTIFIED BY 'your_secure_password';
   GRANT ALL PRIVILEGES ON orders_db.* TO 'orders_app'@'localhost';
   FLUSH PRIVILEGES;
   ```

## Configuration Files

### Development Profile (application.yml)
- Uses `root/root` credentials for quick development setup
- Database auto-creation enabled
- Detailed logging enabled

### Production Profile (application-prod.yml)
- Uses environment variables for credentials
- SSL enabled
- Reduced logging
- Use with: `--spring.profiles.active=prod`

## Environment Variables (for production)

Set these environment variables when running in production:

```bash
export DB_USERNAME=orders_app
export DB_PASSWORD=your_secure_password
```

## Running the Application

1. **Ensure MySQL is running:**
   ```bash
   sudo systemctl status mysql  # Check status
   sudo systemctl start mysql   # Start if not running
   ```

2. **Run the application:**
   ```bash
   # Development mode
   ./mvnw spring-boot:run
   
   # Production mode
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
   ```

3. **Access the application:**
   - REST API: http://localhost:8080/api/orders
   - Health check: http://localhost:8080/actuator/health (if actuator is enabled)

## Database Schema

The application uses Flyway for database migrations. The schema will be automatically created when the application starts:

- `orders` table: Stores order information
- `order_items` table: Stores individual items within orders
- Indexes for performance optimization

## Troubleshooting

1. **Connection refused:**
   - Ensure MySQL service is running
   - Check if MySQL is listening on port 3306: `netstat -tlnp | grep 3306`

2. **Authentication failed:**
   - Verify username/password in application.yml
   - For MySQL 8.0+, ensure user uses correct authentication plugin

3. **Database doesn't exist:**
   - If auto-creation fails, manually create the database using the setup script

4. **Permission denied:**
   - Ensure the MySQL user has proper privileges on the database

## Security Notes

- The default configuration uses simple credentials for development
- For production, always use strong passwords and environment variables
- Consider using MySQL over SSL/TLS in production
- Regularly update MySQL and the MySQL connector dependency