# Docker MySQL Setup for Hexagonal Orders Application

This directory contains Docker Compose configuration for running MySQL locally for the hexagonal orders application.

## Quick Start

1. **Navigate to the docker directory:**
   ```bash
   cd docker
   ```

2. **Start the MySQL container:**
   ```bash
   docker compose up -d
   ```

3. **Verify the containers are running:**
   ```bash
   docker compose ps
   ```

4. **Run the application from the project root:**
   ```bash
   cd ..
   ./mvnw spring-boot:run
   ```

## Services Included

### MySQL Database
- **Image**: mysql:8.0
- **Container Name**: hexagonal-orders-mysql
- **Port**: 3306
- **Database**: orders_db
- **Root Password**: root
- **App User**: orders_app / secure_password

### phpMyAdmin (Optional Web Interface)
- **Image**: phpmyadmin/phpmyadmin:5.2
- **Container Name**: hexagonal-orders-phpmyadmin
- **Port**: 8081
- **URL**: http://localhost:8081
- **Login**: root / root (or orders_app / secure_password)

## Configuration

### Environment Variables
Copy `.env.example` to `.env` and modify as needed:
```bash
cp .env.example .env
```

### Database Credentials
- **Root User**: root / root
- **Application User**: orders_app / secure_password
- **Database**: orders_db

## Docker Commands

### Start Services
```bash
# Start in background
docker compose up -d

# Start with logs
docker compose up

# Start only MySQL (without phpMyAdmin)
docker compose up -d mysql
```

### Stop Services
```bash
# Stop all services
docker compose down

# Stop and remove volumes (⚠️ This will delete all data)
docker compose down -v
```

### View Logs
```bash
# All services
docker compose logs

# MySQL only
docker compose logs mysql

# Follow logs
docker compose logs -f mysql
```

### Database Operations
```bash
# Connect to MySQL container
docker compose exec mysql mysql -u root -p

# Connect with application user
docker compose exec mysql mysql -u orders_app -p orders_db

# Run SQL scripts
docker compose exec mysql mysql -u root -p orders_db < /path/to/script.sql
```

## Data Persistence

- Database data is persisted in Docker volume `mysql_data`
- Data survives container restarts
- To completely reset: `docker-compose down -v`

## Health Checks

The MySQL container includes health checks:
- Checks MySQL connectivity every 20 seconds
- phpMyAdmin waits for MySQL to be healthy before starting

## Networking

- Services communicate via `orders-network` bridge network
- MySQL accessible on localhost:3306
- phpMyAdmin accessible on localhost:8081

## Troubleshooting

### Connection Issues
1. **Check container status:**
   ```bash
   docker compose ps
   ```

2. **Check logs:**
   ```bash
   docker compose logs mysql
   ```

3. **Test connection:**
   ```bash
   docker compose exec mysql mysqladmin ping -u root -p
   ```

### Port Conflicts
If port 3306 is already in use:
1. Stop other MySQL instances
2. Or modify the port in docker-compose.yml:
   ```yaml
   ports:
     - "3307:3306"  # Use port 3307 instead
   ```

### Permission Issues
If you get permission errors:
```bash
# Reset permissions
docker compose down
docker volume rm docker_mysql_data
docker compose up -d
```

## Security Notes

- Default passwords are for development only
- For production, use strong passwords and environment variables
- Consider using Docker secrets for sensitive data
- Limit network access in production environments

## Integration with Application

The Spring Boot application is configured to connect to this MySQL instance:

**Development Profile** (application.yml):
```yaml
datasource:
  url: jdbc:mysql://localhost:3306/orders_db?createDatabaseIfNotExist=true
  username: root
  password: root
```

**Production Profile** (application-prod.yml):
```yaml
datasource:
  url: jdbc:mysql://localhost:3306/orders_db
  username: ${DB_USERNAME:orders_app}
  password: ${DB_PASSWORD:secure_password}
```