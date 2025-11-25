# SSO Demo Project

Project này là ví dụ minh họa **SSO (Single Sign-On) với Keycloak**, gồm:

sso-demo/
├─ keycloak/ (docker config)
├─ backend-app1/ (Spring Boot)
├─ backend-app2/ (Spring Boot)
├─ frontend-app1/ (ReactJS)
└─ frontend-app2/ (ReactJS)

---

## 1️⃣ Keycloak

### 1.1 Chạy Keycloak bằng Docker

Tạo file `docker-compose.yml` trong thư mục `keycloak/`:

```yaml
version: '3.8'
services:
  keycloak:
    image: quay.io/keycloak/keycloak:21.1.1
    environment:
      KEYCLOAK_ADMIN: admin
      KEYCLOAK_ADMIN_PASSWORD: admin
    command: start-dev
    ports:
      - "8080:8080"

cd keycloak
docker-compose up -d

Admin console: http://localhost:8080
User: admin / Password: admin

1.2 Tạo Realm & Clients

Tạo Realm: MyRealm

Tạo Client cho từng app:

Client ID	                            Root URL	            Valid Redirect URIs
app1-client	http://localhost:3000       http://localhost:3000/  *
app2-client	http://localhost:3001       http://localhost:3001/  *
	
Access Type: public (hoặc confidential nếu muốn)
Standard Flow: ON

1.3 Tạo User
Username: chitien
Password: 123456

2️⃣ Backend Spring Boot (app1 / app2)
2.1 Chạy backend
cd backend-app1
./mvnw spring-boot:run

app1: port 8081
app2: port 8082

3️⃣ Frontend React (app1 / app2)
cd frontend-app1
npm install

app1: port 3000
app2: port 3001

3.1 Chạy frontend
npm run dev

app1: http://localhost:3000
app2: http://localhost:3001

4️⃣ Notes
StrictMode React: nếu dev có lỗi instance Keycloak, tạm thời tắt <React.StrictMode> trong main.jsx.
CORS: backend phải config WebMvcConfigurer + SecurityConfig mới cho phép preflight OPTIONS.
Token refresh: FE có thể dùng keycloak.updateToken(30) để refresh JWT trước khi hết hạn.

5️⃣ Chạy toàn bộ
Chạy Keycloak: docker-compose up -d
Chạy backend-app1 (8081) và backend-app2 (8082)
Chạy frontend-app1 (3000) và frontend-app2 (3001)
Truy cập frontend, login Keycloak → gọi API backend → kiểm tra console log.