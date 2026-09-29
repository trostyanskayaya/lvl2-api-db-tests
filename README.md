# e.trostyanskaya
## union-reporting-tests

## Задание - Union Reporting

## Технологии
- Java 21
- Maven 3.8+
- Aquality Selenium 4.4.0
- Selenium 4.18.1
- TestNG 7.10.2
- REST Assured 6.0.1
- Log4J2
- Lombok

## Структура проекта
Проект состоит из одного Maven-модуля: **union-reporting-tests**.
- `main/java/api` - ReportingApi
- `main/java/dto` - Credentials, TestData, TestInfo, TestInfoApi
- `main/java/elements` - RowMapper, TableElement
- `main/java/pages` - AddProjectPage, AllTestsPage, ProjectsPage, TestInfoPage
- `main/java/utils/enums` - Attributes, ReportingApiParams, ReportingEndpoints, TableHeader, TestInfoHeader, AttachmentType
- `main/java/utils/readers` - ConfigReader, CredentialsReader, TestDataReader
- `main/java/utils` - ApiResponse, ApiUtil, DateTimeFormats, JsonParser, StringUtil, EnvironmentUtil, LogUtil, UrlUtil
- `test/java/base` - TestBase
- `test/java/tests` - ReportingTest
- `test/resources` - credentials.example.json, settings.json, testdata.json, log4j2-test.xml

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

**Docker и Docker Compose:**
```bash
docker -version
docker compose version
```

## Разворачивание сервера

**1. Склонировать репозиторий с docker-kit:**
```bash
git clone https://github.com/tquality-education-exam/docker-kits.git
cd docker-kits
```

**2. Получить файл дампа базы данных `dump.sql` из репозитория:**
```
https://github.com/tquality-education-exam/docker-kits/blob/master/dump.sql
```
Положить файл `dump.sql` рядом с `docker-compose.yml`.

**3. В файле `docker-compose.yml` указать свои GitHub логин и пароль:**
```yaml
args:
  - GIT_USR=<git_login>
  - GIT_PWD=<git_password>
```

**4. Запустить сервер:**
```bash
docker compose up -d
```

Сервер будет доступен на `http://localhost:8080`.

## Установка и запуск

**1. Клонировать репозиторий и перейти в ветку:**
```bash
git clone https://github.com/tquality-education/e.trostyanskaya.git
git checkout union-reporting-tests
cd union-reporting-tests
```

**2. Создать файл credentials.json:**
```bash
cp src/test/resources/credentials.example.json src/test/resources/credentials.json
```
Заполнить `credentials.json` своими данными (логин и пароль от сервера).

**3. Собрать проект:**
```bash
mvn clean install -DskipTests
```

**4. Запустить тесты:**
```bash
mvn test
```

## Конфигурация
Файл `src/test/resources/settings.json` содержит настройки браузера и URL:
```json
{
  "browserName": "chrome",
  "apiBaseUrl": "http://localhost:8080/api",
  "baseUrl": "http://localhost:8080/web",
  "isRemote": false,
  "isElementHighlightEnabled": true,
  "driverSettings": {
    "chrome": {
      "startArguments": [
        "--start-maximized",
        "--disable-search-engine-choice-screen"
      ]
    }
  },
  "timeouts": {
    "timeoutImplicit": 0,
    "timeoutCondition": 15,
    "timeoutScript": 10,
    "timeoutPageLoad": 30,
    "timeoutPollingInterval": 300,
    "timeoutCommand": 10
  },
  "retry": {
    "number": 2,
    "pollingInterval": 300
  },
  "logger": {
    "language": "en"
  }
}
```

Файл `src/test/resources/credentials.json` содержит чувствительные данные (не хранится в репозитории):
```json
{
  "login": "your_login",
  "password": "your_password"
}
```

Файл `src/test/resources/testdata.json` содержит тестовые данные:
```json
{
  "variant": 2,
  "projectName": "Nexage",
  "testsSortedBy": "start time",
  "myTestName": "MyTest"
}
```

## Тест-кейс - Работа с Union Reporting

1. Запросом к апи получить токен согласно номеру варианта
2. Перейти на сайт. Пройти необходимую авторизацию. С помощью cookie передать сгенерированный на шаге 1 токен(параметр token). Обновить страницу. 
3. Перейти на страницу проекта Nexage. Запросом к апи получить список тестов в JSON\XML -формате.
4. Вернуться на предыдущую страницу в браузере(страница проектов). Нажать на +Add. В новой вкладке ввести название проекта, сохранить. Закрыть вкладку. Обновить страницу
5. Перейти на страницу созданного проекта. Добавить тест через API(вместе с логом и скриншотом текущей страницы).
6. Перейти на страницу созданного теста.

## Результаты запуска
- **Логи:** `logs/`
