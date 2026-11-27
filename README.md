# Task Manager API

CRUD-сервис для управления задачами, написанный на Java (Spring Boot). Первый проект в портфолио, демонстрирующий базовые навыки работы с REST API, валидацией, обработкой ошибок и тестами.

## Стек технологий
* **Java 21**, **Spring Boot 4.x**
* **PostgreSQL**, **Flyway** (миграции)
* **Spring Data JPA**
* **JUnit 5, Mockito, MockMvc** (тестирование)
* **Gradle**

## Функциональность
* Создание задачи (`POST /api/tasks`)
* Получение списка задач (`GET /api/tasks`)
* Получение задачи по ID (`GET /api/tasks/{id}`)
* Обновление задачи (`PUT /api/tasks/{id}`)
* Изменение статуса (`PATCH /api/tasks/{id}/status`)
* Удаление задачи (`DELETE /api/tasks/{id}`)
* Валидация входных данных
* Глобальная обработка ошибок (400, 404, 500)

## Запуск

### Предварительные требования
* JDK 21
* PostgreSQL
* Созданная БД `task_manager`

### Инструкция
1. Клонируйте репозиторий:
   
    git clone https://github.com/твой-ник/task-manager-api.git
    cd task-manager-api
   
2. Настройте подключение к БД в `src/main/resources/application.properties`.
3. Запустите приложение:
   
    ./gradlew bootRun
   
4. API будет доступно по адресу: `http://localhost:8080`

### Пример запроса
    curl -X POST http://localhost:8080/api/tasks \
      -H "Content-Type: application/json" \
      -d '{"title": "Новая задача", "description": "Описание"}'

## Запуск тестов
    ./gradlew test

## Другие проекты
* [Finance Tracker API](https://github.com/твой-ник/finance-tracker-api) — REST API для учёта финансов с микросервисной архитектурой, транзакциями и отказоустойчивостью.
* [Notification Service](https://github.com/твой-ник/notification-service) — микросервис для отправки уведомлений.