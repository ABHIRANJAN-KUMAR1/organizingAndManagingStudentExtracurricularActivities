# Student Extracurricular Activities

## Run Frontend and Backend

1. Start backend (Spring Boot):
   - `cd backend`
   - `mvn spring-boot:run`

2. Start frontend (Vite):
   - `npm install`
   - `npm run dev`

Frontend runs on http://localhost:5173 and proxies `/api` calls to backend at http://localhost:8080.

## Backend API (Spring Boot)

Base URL: `/api` (configured via Spring context path in backend).

Implemented endpoint groups:
- `/activities` (CRUD, register/unregister, waitlist, comments, ratings, photos, categories, stats)
- `/users` (register, login, me, list/get, profile update, password change, achievements, verify-email, forgot/reset password)
- `/feedbacks`
- `/checkins` (CRUD-style access, bulk check-in, checkout, report, QR token, QR check-in)
- `/tags`
- `/notifications`
- `/notification-settings`
- `/favorites`
- `/certificates` (issue, list/filter, verify)
- `/broadcast`
- `/reminders`
- `/activity-history`
- `/analytics`
- `/calendar`
- `/user-preferences`
- `/ping`

Persistence:
- File-based JSON storage in `backend/data/*.json`
- Missing files are auto-initialized to `[]` at startup

Backend run/build commands:
- Run API server: `cd backend && mvn spring-boot:run`
- Build package: `cd backend && mvn -q -DskipTests package`
