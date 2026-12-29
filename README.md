# Crop Sowing Tracker

Full-stack web application for managing a farm: parcels, crops, sowings and the work done on each sowing, with its cost.
Built with Spring Boot and React as a university project. The user interface is in Serbian.

![Sowings page](docs/sowings.png)

## Features

- Registration with email verification, login with JWT
- Two roles: viewers can only read, admins can also create, edit and delete
- Create, edit, delete and search parcels and crops
- Sowings with status, dates and a list of activities (type, date, cost)
- Export of all sowings to Excel and PDF
- 5-day weather forecast for the user's location, cached for 30 minutes
- Input validation and consistent JSON error responses
- Interactive API documentation (Swagger UI)

| Dashboard | Sowing details |
|---|---|
| ![Dashboard](docs/home.png) | ![Sowing details](docs/details.png) |

<sub>Screenshots use sample data.</sub>

## Tech stack

| Part | Technologies |
|---|---|
| Backend | Java 17, Spring Boot 3.2, Spring Security, JPA / Hibernate, JWT, Caffeine |
| Frontend | React 19, React Router, Axios |
| Database | MySQL 8 |
| Export | Apache POI, OpenPDF |
| Tooling | Maven, npm, Docker Compose, GitHub Actions |

## Getting started

**You need:** Java 17+, Maven, Node.js 20+ and Docker.

1. Clone the repository and create the configuration file:

   ```bash
   git clone https://github.com/ddjole99/crop-sowing-tracker.git
   cd crop-sowing-tracker
   cp .env.example .env
   ```

2. Start MySQL and a local mail inbox:

   ```bash
   docker compose up -d
   ```

3. Start the backend:

   ```bash
   cd backend
   mvn spring-boot:run
   ```

4. In a second terminal, start the frontend:

   ```bash
   cd frontend
   npm ci
   npm start
   ```

5. Open http://localhost:3000 and register. The verification email arrives in the local inbox at http://localhost:8025. Click the link in it, then log in.

Tables and the list of activity types are created on first start.

A registered account can only read. To get an admin account, see [Roles](#roles).

### Without Docker

You can use your own MySQL or MariaDB server (for example from XAMPP) and any SMTP server (for example a free [Mailtrap](https://mailtrap.io) sandbox). Skip step 2 and set these values in `.env`:

```properties
DB_USERNAME=root
DB_PASSWORD=your-database-password

MAIL_HOST=sandbox.smtp.mailtrap.io
MAIL_PORT=2525
MAIL_USERNAME=your-mailtrap-username
MAIL_PASSWORD=your-mailtrap-password
MAIL_AUTH=true
MAIL_STARTTLS=true
```

The database is created automatically. The verification email arrives in your Mailtrap sandbox.

### Troubleshooting

- **Port 3306 is already in use:** set `DB_PORT=3307` in `.env`. Docker Compose and the backend both read it.
- **`Could not resolve placeholder 'JWT_SECRET'`:** the `.env` file is missing. It belongs in the project root, next to `backend/` and `frontend/`.
- **PowerShell blocks `npm`:** use `npm.cmd` instead, or run the commands in Command Prompt.

## Configuration

All settings are in `.env`, which is not committed.

| Variable | Purpose |
|---|---|
| `DB_*` | MySQL connection |
| `JWT_SECRET` | Token signing key, at least 32 characters |
| `ADMIN_USERNAME`, `ADMIN_EMAIL`, `ADMIN_PASSWORD` | Optional. First admin account, see [Roles](#roles) |
| `MAIL_*` | SMTP server |
| `OPENWEATHER_API_KEY` | Optional. Without it, everything except the forecast works |

## Roles

Permissions apply to parcels, crops and sowings.

| Role | Permissions |
|---|---|
| `VIEWER` | `READ` (including export) |
| `ADMIN` | `READ`, `WRITE`, `EDIT`, `DELETE` |

Registration always creates a `VIEWER`. To create the first admin, set `ADMIN_USERNAME`, `ADMIN_EMAIL` and `ADMIN_PASSWORD` in `.env` and start the backend. The account is created only if neither the username nor the email is taken.

To promote an existing account, run this and then log in again:

```sql
UPDATE administrator SET role = 'ADMIN' WHERE username = 'your-username';
```

## API

With the backend running, open http://localhost:8080/swagger-ui.html. Log in through `/api/auth/login`, then paste the token into **Authorize**.

| Endpoint | Description |
|---|---|
| `POST /api/auth/register`, `/login` | Registration and login |
| `GET /api/auth/verify` | Email verification |
| `/api/parcele` | Parcels: CRUD and `/search` |
| `/api/kulture` | Crops: CRUD and `/search` |
| `/api/setve` | Sowings with activities: CRUD |
| `GET /api/setve/export/xlsx`, `/pdf` | Reports |
| `GET /api/aktivnost` | Activity types |
| `GET /api/weather?lat=&lon=` | Forecast |

Everything except `/api/auth` and `/api/weather` requires an `Authorization: Bearer <token>` header.

## Project structure

```
backend/    Spring Boot API: controller -> service -> repository -> entity, with DTOs and mappers
frontend/   React app: pages, components, api
docs/       Screenshots
```

## Tests

```bash
cd backend
mvn test
```

## Known limitations

- All users see the same data; there is no screen for managing roles.
- Tests cover JWT handling, crop mapping, and roles on the crop endpoints. Tests against a real database are the next step.
- The schema is managed by Hibernate (`ddl-auto=update`), not by migrations.
