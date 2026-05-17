# Vanshavriksh Backend

Spring Boot backend for **Jamsi's Lineage Tree**, a private family ancestry archive with public read access and JWT-protected admin tools.

The active frontend is a separate Vite React app at:

```text
/Users/pws/workspace/family-tree-pro-main
```

This backend repository no longer contains a frontend folder.

---

## Current Snapshot

| Area | Status |
|------|--------|
| Member CRUD + paginated list | Done |
| Search by member name | Done |
| Marriages + parent-child relations | Done |
| Tree APIs with root, depth, and lazy children | Done |
| JWT admin login + login rate limiting | Done |
| Public read, admin writes | Done |
| Member photo upload | Done |
| Gallery image repository | Done |
| News updates managed by admins | Done |
| Cloudinary-ready image storage | Done |
| PostgreSQL schema + seed data | Done |
| Swagger/OpenAPI | Done |
| Docker + compose | Done |

---

## Project Layout

```text
vanshavriksh-backend/
├── src/main/java/com/vanshavriksh/backend/
│   ├── config/          # Security, JWT, CORS, Cloudinary, static uploads
│   ├── controller/      # Auth, members, tree, relations, gallery, updates
│   ├── dto/             # API request/response records
│   ├── entity/          # JPA entities
│   ├── repository/      # Spring Data repositories
│   └── service/         # Business logic and image storage
├── src/main/resources/
│   ├── application.yml
│   ├── schema.sql
│   └── data.sql
├── Dockerfile
├── docker-compose.yml
├── DEPLOY.md
└── README.md
```

---

## Related Frontend

The active frontend is:

```text
/Users/pws/workspace/family-tree-pro-main
```

Frontend stack:

- Vite + React + TypeScript
- Tailwind + shadcn/ui
- React Router
- React Flow for tree rendering
- Axios API client with JWT handling

Important frontend routes:

| Route | Purpose |
|-------|---------|
| `/public-home` | Home page |
| `/legend` | Static "The Legend of Jamsi" stories |
| `/gallery` | Public picture repository and upload |
| `/updates` | Public expandable updates |
| `/search` | Member search |
| `/profile/:id` | Member profile |
| `/tree/:rootId` | Interactive family tree |
| `/admin/login` | Admin login |
| `/admin/dashboard` | Admin quick actions and members |
| `/admin/member-form` | Add/edit member |
| `/admin/marriage` | Add marriage |
| `/admin/relation` | Add parent-child relation |
| `/admin/merge` | Merge duplicate members |
| `/admin/updates` | Manage news updates |

Frontend env:

```text
VITE_API_BASE_URL=http://localhost:8080
```

---

## Prerequisites

- Java 21
- Maven 3.9+
- PostgreSQL
- Optional: IntelliJ, DBeaver, Postman

---

## Local Database Setup

Create the database once:

```sql
CREATE DATABASE vanshavriksh;
```

Then either:

- Let Spring run `schema.sql` and `data.sql` with `spring.sql.init.mode=always`, or
- Run `src/main/resources/schema.sql` manually in DBeaver/psql.

The app uses `spring.jpa.hibernate.ddl-auto=validate`, so tables must exist before Hibernate validation completes. `schema.sql` contains all current tables, including `gallery_images` and `news_updates`.

If `app_users` is empty, the backend creates the first admin user from `ADMIN_USERNAME` and `ADMIN_PASSWORD`.

---

## Environment Variables

| Variable | Purpose |
|----------|---------|
| `PORT` | Server port for cloud hosts, default `8080` |
| `DB_URL` | JDBC URL, e.g. `jdbc:postgresql://localhost:5432/vanshavriksh` |
| `DB_USERNAME` | Database username |
| `DB_PASSWORD` | Database password |
| `JWT_SECRET` | Long HMAC secret for JWT signing |
| `JWT_EXPIRATION_MS` | Token lifetime, default `86400000` |
| `ADMIN_USERNAME` | Bootstrap admin username |
| `ADMIN_PASSWORD` | Bootstrap admin password |
| `APP_CORS_ORIGINS` | Comma-separated allowed frontend origins |
| `UPLOAD_DIR` | Local fallback upload directory, default `uploads` |
| `CLOUDINARY_CLOUD_NAME` | Cloudinary cloud name |
| `CLOUDINARY_API_KEY` | Cloudinary API key |
| `CLOUDINARY_API_SECRET` | Cloudinary API secret |
| `MAX_LOGIN_ATTEMPTS` | Failed login attempts before lockout |
| `LOGIN_WINDOW_MS` | Login lockout window in ms |
| `APP_DEV_RESEED_ON_START` | If `true`, truncates app data and reloads seed data |

Security note: do not commit real secrets. Use IntelliJ run configuration, Render env vars, Vercel env vars, or local ignored env files.

---

## Image Storage

Uploads support two modes:

- **Local development:** if Cloudinary vars are missing, images are saved under `UPLOAD_DIR` and served from `/uploads/**`.
- **Cloud deployment:** if all Cloudinary vars are set, member photos and gallery images upload to Cloudinary, and the secure Cloudinary URL is stored in PostgreSQL.

This keeps local IntelliJ development simple while making free-tier cloud deployment safer.

---

## Run Backend Locally

```bash
mvn spring-boot:run
```

Or:

```bash
mvn clean install -DskipTests
java -jar target/vanshavriksh-backend-0.0.1-SNAPSHOT.jar
```

Default URLs:

- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Local uploads: `http://localhost:8080/uploads/...`

---

## API Reference

### Auth

| Method | Path | Access |
|--------|------|--------|
| POST | `/admin/login` | Public |

Use protected routes with:

```text
Authorization: Bearer <accessToken>
```

### Members

| Method | Path | Access |
|--------|------|--------|
| GET | `/members?page=0&size=20&sortBy=id&direction=asc` | Public |
| GET | `/members/{id}` | Public |
| GET | `/search?name=` | Public |
| POST | `/members` | JWT |
| PUT | `/members/{id}` | JWT |
| DELETE | `/members/{id}` | JWT |
| POST | `/members/{id}/photo` | JWT multipart, part name `file` |
| POST | `/members/merge` | JWT |

### Relationships and Tree

| Method | Path | Access |
|--------|------|--------|
| POST | `/marriages` | JWT |
| POST | `/relations/child` | JWT |
| GET | `/tree/root/{id}?depth=` | Public |
| GET | `/tree/children/{parentId}?depth=` | Public |

### Gallery

| Method | Path | Access |
|--------|------|--------|
| GET | `/gallery/images?page=0&size=24` | Public |
| POST | `/gallery/images` | Public multipart |

Gallery upload fields: `file`, `title`, optional `description`, optional `uploadedBy`.

### Updates

| Method | Path | Access |
|--------|------|--------|
| GET | `/updates?page=0&size=20` | Public, active only |
| GET | `/updates/{id}` | Public |
| GET | `/admin/updates?page=0&size=50` | JWT, includes inactive |
| POST | `/updates` | JWT |
| PUT | `/updates/{id}` | JWT |
| DELETE | `/updates/{id}` | JWT |

---

## Quick Smoke Test

Login:

```bash
curl -s -X POST http://localhost:8080/admin/login \
  -H 'Content-Type: application/json' \
  -d '{"username":"admin","password":"admin"}'
```

Members:

```bash
curl -s 'http://localhost:8080/members?page=0&size=10'
```

Updates:

```bash
curl -s 'http://localhost:8080/updates'
```

---

## Docker

```bash
docker compose up --build
```

Backend:

```text
http://localhost:8080
```

---

## Free-Tier Deployment Plan

Recommended zero-cost launch stack:

| Layer | Service |
|-------|---------|
| Frontend | Vercel Hobby |
| Backend | Render Free Web Service |
| Database | Supabase Free Postgres |
| Image storage | Cloudinary Free |

Deployment flow:

1. Push backend to GitHub.
2. Push frontend to GitHub.
3. Create Supabase project and run `schema.sql`, then optional `data.sql`.
4. Create Cloudinary account and copy cloud name, API key, and API secret.
5. Create Render web service from the backend repo using the Dockerfile.
6. Set Render env vars: database, JWT, admin, CORS, Cloudinary.
7. Create Vercel project from the frontend repo.
8. Set Vercel `VITE_API_BASE_URL` to the Render backend URL.
9. Set backend `APP_CORS_ORIGINS` to the Vercel frontend URL.
10. Smoke test public pages, admin login, member creation, photo upload, gallery upload, and updates.

Free-tier limitations:

- Render free services can sleep after inactivity.
- Supabase free projects have database/storage limits and may pause under inactivity.
- Cloudinary free has monthly usage limits.

---

## Troubleshooting

| Symptom | Likely cause | What to do |
|---------|--------------|------------|
| Missing table validation error | Schema not applied | Run `schema.sql` or verify `spring.sql.init.mode=always` |
| Login fails with `admin/admin` | Env vars or existing admin user differ | Check `ADMIN_USERNAME`, `ADMIN_PASSWORD`, and `app_users` |
| 401 on writes | Missing/expired JWT | Login again and send Bearer token |
| CORS error | Frontend origin not allowed | Set `APP_CORS_ORIGINS` to frontend URL |
| Images disappear in cloud | Local disk storage used | Set all Cloudinary env vars |
| Gallery upload fails | Missing file/title or Cloudinary env issue | Check multipart fields and backend logs |
| Backend starts locally but not on Render | Port mismatch or env issue | Confirm `PORT`, DB env vars, and logs |

---

## Verification

Backend:

```bash
mvn test
```

Frontend, from `/Users/pws/workspace/family-tree-pro-main`:

```bash
npm run build
```
