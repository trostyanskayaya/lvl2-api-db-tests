# e.trostyanskaya
# rest-api-task

## Задание - REST API (GET/POST)
Тестирование API [JSONPlaceholder](https://jsonplaceholder.typicode.com/)

## Технологии
- Java 21
- Maven 3.8+
- REST Assured 6.0.1
- TestNG 7.10.2
- Aquality Selenium 4.4.0
- Log4J2

## Структура проекта

Проект состоит из одного Maven-модуля: **jsonplaceholder**.

- `main/java/models` - Address, Company, Geo, Post, PostCreate, User
- `main/java/utils` - Endpoints (enum), RandomUtil, ApiUtil, Specifications
- `main/java/utils/readers` - ConfigReader, TestDataReader
- `test/java/base` - PostTestBase, TestBase
- `test/java/tests` - PostTest, UserTest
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

## Установка и запуск

**1. Клонировать репозиторий и перейти в ветку:**
```bash
git clone https://github.com/tquality-education/e.trostyanskaya.git
git checkout rest-api-task
cd jsonplaceholder
```

**2. Собрать проект:**
```bash
mvn clean install -DskipTests
```

**3. Запустить все тесты:**
```bash
mvn test
```

## Конфигурация
Файл `src/test/resources/settings.json`:
```json
{
  "baseUrl": "https://jsonplaceholder.typicode.com",
  "browserName": "chrome",
  "isRemote": false,
  "timeouts": {
    "timeoutImplicit": 0,
    "timeoutCondition": 10,
    "timeoutPageLoad": 30
  },
  "logger": {
    "language": "en"
  },
  "retry": {
    "number": 2,
    "pollingInterval": 300
  }
}
```

Файл `src/test/resources/testdata.json`:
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
  }
}
```

## Тест-кейс
- step 1. getAllPostsTest - получение всех постов, проверка статуса 200, список в теле - json и сортировка по id
- step 2. getPostTest - получение поста с конкретным id, проверка данных
- step 3. getPostErrorTest - получение несуществующего поста по id, проверка статуса 404
- step 4. createRandomPostTest - создание поста со случайными данными, проверка статуса 201
- step 5. getAllUsersTest - получение всех пользователей, проверка данных ожидаемого пользователя с конкретным id
- step 6. getUserByIdTest - получение ожидаемого пользователя по id, сравнение с данными из шага 5

## Результаты запуска
- **Логи:** `logs/`