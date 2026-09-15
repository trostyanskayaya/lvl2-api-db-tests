# e.trostyanskaya
## database-task

## Задание - База данных

## Технологии
- Java 21
- Maven 3.8+
- Hibernate ORM 6.4.4
- MySQL Connector 8.3.0
- TestNG 7.10.0
- Aquality Selenium 4.4.0
- REST Assured 6.0.1
- Log4J2
- Lombok

## Структура проекта
Проект состоит из одного Maven-модуля: **database**.
- `main/java/db/entities` - AuthorEntity, ProjectEntity, SessionEntity, StatusEntity, TestEntity
- `main/java/db/repositories` - AbstractRep, CrudRepository, AuthorRep, ProjectRep, SessionRep, StatusRep, TestRep
- `main/java/db` - DbManager, HibernateUtil
- `main/java/dto` - Address, Company, Geo, Post, PostCreate, TestData, User
- `main/java/utils` - ApiResponse, MockUtil, RandomUtil, Specifications, TestEntityUtil, ApiUtil, Endpoints, PostApi, UserApi
- `main/java/utils/readers` - ConfigReader, TestDataReader
- `main/resources` - hibernate.cfg.xml
- `test/java/base` - TestBase, DbBase, CopiesBase, PostBase
- `test/java/tests` - PostUserTest, TestDataProcessingTest
- `test/resources` - settings.json, testdata.json, log4j2-test.xml

## Предварительные требования
Установите следующие инструменты:

**Java 21:**
```bash
java -version
```

**Maven 3.8+:**
```bash
mvn -version
```

**Docker Desktop:**
скачать с [docker.com](https://www.docker.com/products/docker-desktop/)
```bash
docker -v
```

## Установка и запуск

**1. Клонировать репозиторий и перейти в ветку:**
```bash
git clone https://github.com/tquality-education/e.trostyanskaya.git
git checkout database-task
cd database
```

**2. Запустить MySQL в Docker:**
```bash
docker run --name mysql-union -e MYSQL_ROOT_PASSWORD=root -p 3307:3306 -d mysql:8.0
docker exec -i mysql-union mysql -uroot -proot < dump.sql
```

**3. Собрать проект:**
```bash
mvn clean install -DskipTests
```

**4. Запустить все тесты:**
```bash
mvn test
```

## Конфигурация
Перед запуском заполни в `src/main/resources/hibernate.cfg.xml`:
- `hibernate.connection.username` - имя пользователя MySQL
- `hibernate.connection.password` - пароль MySQL

Файл `src/main/resources/testdata.json`:
```json
{
  "postId": 99,
  "postIdError": 150,
  "postUserId": 10,
  "titleLength": 10,
  "bodyLength": 30,
  "createPostUserId": 1,
  "expectedUser": {
    "id": 5,
    "name": "Chelsey Dietrich",
    "username": "Kamren",
    "email": "Lucio_Hettinger@annie.ca",
    "address": {
      "street": "Skiles Walks",
      "suite": "Suite 351",
      "city": "Roscoeview",
      "zipcode": "33263",
      "geo": {
        "lat": -31.8129,
        "lng": 62.5342
      }
    },
    "phone": "(254)954-1289",
    "website": "demarco.info",
    "company": {
      "name": "Keebler LLC",
      "catchPhrase": "User-centric fault-tolerant solution",
      "bs": "revolutionize end-to-end systems"
    }
  },
  "projectName": "jsonplaceholder",
  "authorName": "Liza Trostyanskaya",
  "authorLogin": "trostyanskayayaya",
  "authorEmail": "trostyanskaya.e.m@gymn1sam.ru",
  "env": "local",
  "mockMaxSeconds": 30
}
```

Файл `src/test/resources/settings.json`:
```json
{
  "baseUrl": "https://jsonplaceholder.typicode.com",
  "browser": "chrome",
  "logger": {
    "language": "en"
  }
}
```

## Тест-кейсы

**Тест-кейс 1. Добавление новой записи**
- Запустить REST API тест `PostUserTest`
- Сохранить результата каждого теста в таблицу `test`.

**Тест-кейс 2. Обработка тестовых данных**
- выбрать тесты из БД где ID содержит две повторяющиеся цифры подряд (не более 10)
- скопировать с текущим проектом и автором
- имитировать запуск каждого теста через `MockUtil`
- удалить скопированные записи

## Результаты запуска
- **Логи:** `logs/`