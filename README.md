# Spring Security Demo - Защита методов

Минимальное приложение для демонстрации Spring Security на уровне методов.

## Запуск
1. `mvn clean spring-boot:run`
2. Откройте http://localhost:8080

## Endpoint'ы

### Открытые (без авторизации)
- `GET /products/public` - доступен всем

### Защищённые (требуют логина)
- `GET /products/secured` - доступен любому авторизованному

### Защищённые методами
- `GET /admin/read-info` - только роль READ (`@Secured`)
- `GET /admin/write-info` - только роль WRITE (`@RolesAllowed`)
- `GET /admin/write-or-delete-info` - роль WRITE или DELETE (`@PreAuthorize`)
- `GET /admin/check-username?username=X` - только для пользователя X

## Учётные данные
- **reader / reader** - роль READ
- **writer / writer** - роль WRITE
- **deleter / deleter** - роль DELETE

## Технологии
- Java 17
- Spring Boot 3.2.0
- Spring Security 6.2.0
- Maven