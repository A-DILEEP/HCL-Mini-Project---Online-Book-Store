# Bookstore Frontend (for CORS-enabled backend)

- **User**: Click any book row to add it to cart. Includes pagination, search (`q`), sort (`title|author|price`, `dir`), filters (`genre`, `inStock`).
- **Admin**: Same listing controls + **Add** and **Delete** books.
- **Cart**: remove items and **Checkout**.

## Dev setup
1) Start the backend (port 8080):
```bash
mvn spring-boot:run
```
2) Start this frontend:
```bash
npm install
npm run dev
```
Open http://localhost:5173

## Why it works
- Frontend calls **`/api/...`** (relative). Vite dev server proxies to **`http://localhost:8080`**.
- Backend also has **CORS enabled** for `http://localhost:5173`, so direct calls or Postman tests work too.

## Change backend host/port
Edit `vite.config.js` → `server.proxy['/api'].target`.
