# URL Shortener – Spring Boot + MySQL + JWT

A REST API project with user registration/login, JWT authentication, BCrypt password hashing, URL CRUD, ownership checks, and public short-link redirection.

## Requirements
- JDK 17+
- Maven 3.9+
- MySQL 8+

## Setup
1. Create a database (optional; the JDBC URL also requests auto-creation):
   ```sql
   CREATE DATABASE url_shortener;
   ```
2. Set your MySQL credentials and a strong Base64 JWT key as environment variables.

   **PowerShell example:**
   ```powershell
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="your_mysql_password"
   $env:JWT_SECRET=[Convert]::ToBase64String([System.Security.Cryptography.RandomNumberGenerator]::GetBytes(32))
   ```
   Keep the JWT secret private. Do not commit it to Git.
3. Open this folder in IntelliJ IDEA and reload the Maven project.
4. Run `UrlShortenerApplication.java`, or run:
   ```bash
   mvn spring-boot:run
   ```

The application starts at `http://localhost:8080`.

## API endpoints

| Method | Endpoint | Auth |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| POST | `/api/urls` | Bearer JWT |
| GET | `/api/urls` | Bearer JWT |
| GET | `/api/urls/{id}` | Bearer JWT |
| PUT | `/api/urls/{id}` | Bearer JWT |
| DELETE | `/api/urls/{id}` | Bearer JWT |
| GET | `/{shortCode}` | Public redirect |

### Register
`POST /api/auth/register`
```json
{"username":"lathika","password":"password123"}
```

### Login
`POST /api/auth/login`
```json
{"username":"lathika","password":"password123"}
```
Copy the returned `token`. For protected requests set:
`Authorization: Bearer YOUR_TOKEN`

### Create short URL
`POST /api/urls`
```json
{"originalUrl":"https://www.youtube.com"}
```

### Update short URL
`PUT /api/urls/1`
```json
{"originalUrl":"https://www.google.com"}
```

### Read and delete
- `GET /api/urls`
- `GET /api/urls/1`
- `DELETE /api/urls/1`

Open the returned `shortUrl` in a browser to redirect to the original URL.

## Security notes
- Passwords are stored as BCrypt hashes.
- JWT is stateless and required for URL management.
- Each user can only read/update/delete their own URL records.
- Only HTTP and HTTPS destination URLs are accepted.
- For production, add rate limiting, HTTPS, CORS allow-listing, database migrations, secret management, and redirect-abuse protections.
