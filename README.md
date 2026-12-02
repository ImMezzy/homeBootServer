## Запуск

Команды выполняются из этой папки в PowerShell 7.1 или новее. Docker Desktop должен работать. Сначала задайте пароль базы, который будет применён при создании нового тома:

```powershell
$env:DB_PASSWORD = 
$env:POSTGRES_PORT = '15432'
$env:DB_URL = 'jdbc:postgresql://localhost:15439/tournament_management'
docker compose up -d --wait postgres
$env:APP_BOOTSTRAP_ADMIN_ENABLED = 'true'
$env:APP_BOOTSTRAP_ADMIN_USERNAME = 'course-admin'
$env:APP_BOOTSTRAP_ADMIN_EMAIL = 'admin@example.test'
$env:APP_BOOTSTRAP_ADMIN_PASSWORD = 
.\mvnw.cmd clean package
.\mvnw.cmd spring-boot:run
```

Пароль администратора должен иметь длину 15–64 символа и занимать не более 72 байт UTF-8. Это явное ограничение используемого bcrypt. Пробелы пароля не обрезаются.

Откройте `http://localhost:8080/users/login`. Войдите как `course-admin` с заданным паролем. После первого создания остановите Java, выполните команду ниже и запустите снова:

```powershell
$env:APP_BOOTSTRAP_ADMIN_ENABLED = 'false'
```
Миграция V3 создаёт пользователей, роли и их связь.

## Что разрешено

Посетитель без входа читает учебный каталог и может зарегистрироваться. Регистрация всегда назначает только USER. Любой вошедший пользователь видит собственный профиль. Только ADMIN открывает формы и изменяет компании или сотрудников. Роль MODERATOR подготовлена в справочнике, но расширение её возможностей оставлено самостоятельному варианту.
