# 🏨 HotelMaster
HotelMaster — базовая система бронирования отеля с JWT-аутентификацией и ролевой моделью доступа.

### 🎯 Цели задания

* реализовать регистрацию и логин пользователя;
* выдать JWT Access Token (без Refresh Token);
* сделать защищённые эндпоинты;
* настроить роли пользователей;
* реализовать минимальный функционал номер → бронь;
* протестировать API через Postman.

### Модель данных

### 1.1 User

| Поле     | Тип    |
|----------|--------|
| id       | Long   |
| username | String |
| password | String |
| role     | Enum (`CUSTOMER`, `ADMIN`) |

---

### 1.2 Room

| Поле          | Тип     |
|---------------|---------|
| id            | Long    |
| roomNumber    | String  |
| pricePerNight | double  |
| available     | boolean |

---

## 2. JWT Авторизация

### Требования

- Access Token — **20 минут**
- Algorithm — **HS256**

### Поля в JWT

- `subject` — username
- `role` — `CUSTOMER` или `ADMIN`
- `issuedAt`
- `expiration`

### Реализация

#### JwtService
- `generateToken(UserDetails userDetails)`
- `extractUsername(String token)`
- `extractRole(String token)`
- `isTokenValid(String token, UserDetails userDetails)`

#### JwtAuthFilter
- чтение header `Authorization`
- проверка валидности JWT
- извлечение username
- загрузка `UserDetails`
- установка `Authentication` в `SecurityContext`

---

## 3. SecurityConfig

### Разрешено без авторизации

- `/api/auth/**`
- `/swagger-ui/**`
- `/v3/api-docs/**`

Все остальные запросы требуют авторизации.

### Роли доступа

| URL              | Доступ           |
|------------------|------------------|
| `/api/rooms/**`  | CUSTOMER, ADMIN  |
| `/api/admin/**`  | ADMIN            |

---

## 4. Эндпоинты (всего 5)

### 4.1 Авторизация

#### POST `/api/auth/register`

- создаёт пользователя с ролью `CUSTOMER`
- пароль шифруется с использованием **BCrypt**

---

#### POST `/api/auth/login`

Возвращает:

```json
{
  "token": "...",
  "role": "CUSTOMER"
}
4.2 Room API
GET /api/rooms
список всех доступных номеров
роли: CUSTOMER, ADMIN
POST /api/admin/rooms
доступ только для ADMIN
создание нового номера
Пример запроса:
{
  "roomNumber": "101",
  "pricePerNight": 120.0,
  "available": true
}
PUT /api/admin/rooms/{id}
доступ только для ADMIN
изменение данных номера
5. Обработка ошибок
Ситуация	HTTP статус
Пользователь уже существует	400
Неверный пароль	401
Невалидный токен	401
Нет доступа (роль не подходит)	403
6. Требования к качеству кода
Обязательно:
использовать DTO для входных данных;
шифровать пароль с помощью BCrypt;
вынести JWT-секрет в application.properties;
разделить проект на слои:
controller/
service/
repo/
security/
auth/
model/
использовать @Valid для входных DTO.
7. Тестирование в Postman
Register
пользователь успешно создаётся
Login
возвращается JWT и роль
GET /api/rooms
работает с токеном
без токена → 403
POST /api/admin/rooms
CUSTOMER → 403
ADMIN → 200
Invalid Token Test
401