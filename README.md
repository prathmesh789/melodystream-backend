# MelodyStream — Spring Boot Backend

Spring Boot + MySQL REST API built as an **MCA Academic Project** to power the [melodystream-android](https://github.com/prathmesh789/melodystream-android) music streaming app.

## Tech Stack
- **Framework:** Java 11, Spring Boot 3.2, Spring Data JPA (Hibernate)
- **Database:** MySQL 8
- **External API:** Jamendo Music API v3.0 (via `RestTemplate`)
- **Tools:** Maven, Lombok

## Key Features
- **Email OTP Authentication (`/api/auth`):** Generates 6-digit OTPs stored in MySQL with 5-minute expiry and single-use validation, auto-registering or verifying users on login.
- **Song Catalog CRUD & Search (`/api/songs`):** Full CRUD endpoints plus case-insensitive JPQL search by title/artist and filters by artist or genre.
- **Jamendo Track Import (`/api/jamendo`):** Fetches royalty-free MP3 tracks, album art, and metadata by genre or keyword from Jamendo v3.0 and persists them in MySQL.

## Main Endpoints
| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/auth/send-otp` | Generate and store a 6-digit OTP for an email |
| `POST` | `/api/auth/verify-otp` | Verify OTP and authenticate/create user |
| `GET` | `/api/songs` | List all songs |
| `GET` | `/api/songs/{id}` | Get song by ID |
| `POST` | `/api/songs` | Add a new song |
| `PUT` | `/api/songs/{id}` | Update a song |
| `DELETE` | `/api/songs/{id}` | Delete a song |
| `GET` | `/api/songs/search?query=...` | Search songs by title or artist |
| `GET` | `/api/songs/artist/{artist}` | Filter songs by artist |
| `GET` | `/api/songs/genre/{genre}` | Filter songs by genre |
| `GET` | `/api/jamendo/import/genre?name=rock&limit=10` | Import tracks from Jamendo by genre |
| `GET` | `/api/jamendo/import/search?query=jazz&limit=10` | Import tracks from Jamendo by search query |

## Setup
1. Create a MySQL database named `melodystream`.
2. Set environment variables (or update `src/main/resources/application.properties`):
   - `DB_PASSWORD` — your MySQL password
   - `JAMENDO_CLIENT_ID` — your Jamendo API client ID
3. Run the server:
   ```bash
   ./mvnw spring-boot:run
   ```
   The API starts on `http://localhost:8080`.
