# Deployment Guide

Recommended free-tier stack:

- Frontend: Vercel Hobby
- Backend: Render Free Web Service
- Database: Supabase Free Postgres
- Image storage: Cloudinary Free

---

## Backend on Render

Use this repository and deploy with the included `Dockerfile`.

Set these Render environment variables:

```text
DB_URL=jdbc:postgresql://<supabase-host>:5432/postgres?sslmode=require
DB_USERNAME=<supabase-user>
DB_PASSWORD=<supabase-password>
JWT_SECRET=<long-random-secret>
JWT_EXPIRATION_MS=86400000
ADMIN_USERNAME=<admin-user>
ADMIN_PASSWORD=<strong-admin-password>
APP_CORS_ORIGINS=https://<your-vercel-app>.vercel.app
CLOUDINARY_CLOUD_NAME=<cloudinary-cloud-name>
CLOUDINARY_API_KEY=<cloudinary-api-key>
CLOUDINARY_API_SECRET=<cloudinary-api-secret>
```

`PORT` is handled by Render and the app reads it through `server.port=${PORT:8080}`.

Cloudinary variables are important on free hosting. Without them, uploads fall back to local disk, which is not reliable for persistent production storage.

---

## Database on Supabase

1. Create a Supabase project.
2. Open the SQL editor.
3. Run `src/main/resources/schema.sql`.
4. Optionally run `src/main/resources/data.sql` for sample family data and seed updates.
5. Copy the connection details into Render env vars.

Keep `APP_DEV_RESEED_ON_START=false` in production.

---

## Frontend on Vercel

Deploy the separate frontend project:

```text
/Users/pws/workspace/family-tree-pro-main
```

Set this Vercel environment variable:

```text
VITE_API_BASE_URL=https://<your-render-backend>.onrender.com
```

Build command:

```bash
npm run build
```

Output directory:

```text
dist
```

After Vercel gives you the frontend URL, update Render:

```text
APP_CORS_ORIGINS=https://<your-vercel-app>.vercel.app
```

---

## Smoke Test After Deploy

1. Open frontend home page.
2. Open `/search`, `/tree/1`, `/legend`, `/gallery`, and `/updates`.
3. Login at `/admin/login`.
4. Create a member.
5. Upload a member photo.
6. Add a gallery image.
7. Add a news update from `/admin/updates`.
8. Confirm public `/updates` and `/gallery` show the new content.

---

## Free-Tier Notes

- Render free services may sleep when inactive.
- First request after sleep can be slow.
- Supabase free has database/storage limits.
- Cloudinary free has monthly usage limits.
- Use strong secrets even for free-tier deployment.
