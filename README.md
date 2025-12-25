# Spring Security Demo

Минимальное приложение для демонстрации Spring Security.

## Запуск
1. `mvn clean spring-boot:run`
2. Откройте http://localhost:8080

## Endpoint'ы

### Открытые (без авторизации)
- `GET /products/public` - доступен всем

### Защищённые (требуют логина)
- `GET /products/secured` - доступен после входа
- `GET /products/admin` - доступен после входа

## Учётные данные
- **Логин:** `user`
- **Пароль:** `password`

## Технологии
- Java 17
- Spring Boot 3.2.0
- Spring Security 6.2.0
- Maven