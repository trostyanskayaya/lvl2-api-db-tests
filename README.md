# e.trostyanskaya
## yandex-disk

## Задание - Яндекс Диск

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
Проект состоит из одного Maven-модуля: **yandex-disk**.
- `main/java/api` - DiskApi
- `main/java/dto` - ResourceResponse, TestData, UploadLinkResponse
- `main/java/pages` - DiskMainPage, DiskPage, DocumentPage, ImagePage, LoginPage, PasswordPage, PushCodePage, WebauthnPage
- `main/java/utils/readers` - ConfigReader, TestDataReader
- `main/java/utils` - ApiResponse, ApiUtil, Attribute, ContentTypes, DiskApiParams, DiskEndpoints, FileUtil, JsUtil, RandomUtil, ResourceDir
- `main/resources/js` - getDocumentContent.js, scrollToCenter.js
- `test/java/base` - TestBase
- `test/java/tests` - YandexDiskTest
- `test/resources` - settings.json, testdata.json, log4j2-test.xml
- `test/resources/images` - test-image.jpg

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
git checkout yandex-disk
cd yandex-disk
```

**2. Собрать проект:**
```bash
mvn clean install -DskipTests
```

**3. Запустить тесты:**
```bash
mvn test -DYANDEX_LOGIN=<логин> -DYANDEX_PASSWORD=<пароль> -DYANDEX_OAUTH_TOKEN=<токен>
```

**Запуск в Firefox:**
```bash
mvn test -DYANDEX_LOGIN=<логин> -DYANDEX_PASSWORD=<пароль> -DYANDEX_OAUTH_TOKEN=<токен> -Dbrowser=firefox
```

Или изменить в `src/test/resources/settings.json`:
```json
{
  "browserName": "firefox"
}
```

## Конфигурация
Файл `src/test/resources/settings.json`:
```json
{
  "browserName": "chrome",
  "apiBaseUrl": "https://cloud-api.yandex.net",
  "baseUrl": "https://disk.yandex.ru/",
  "isRemote": false,
  "isElementHighlightEnabled": true,
  "driverSettings": {
    "chrome": {
      "startArguments": [
        "--start-maximized",
        "--disable-search-engine-choice-screen"
      ]
    },
    "firefox": {
      "startArguments": [
        "--start-maximized"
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

Чувствительные данные передаются через переменные окружения или параметры запуска:
- `YANDEX_LOGIN` - логин Яндекс аккаунта
- `YANDEX_PASSWORD` - пароль Яндекс аккаунта
- `YANDEX_OAUTH_TOKEN` - OAuth токен Яндекс.Диска

## Тест-кейс - Работа с файлами на Яндекс.Диске

1. [UI] Перейти на сайт https://disk.yandex.ru/
2. [UI] Авторизоваться.
3. [API] С помощью запроса к API добавить текстовый файл со случайным текстом, убедиться что ответ вернулся с кодом 201.
4. [UI] Не обновляя страницу убедиться, что добавленный файл появился на диске, имя файла соответствует отправленному.
5. [UI] Открыть документ в новой вкладке, убедиться что содержимое документа соответствует содержимому в отправленном файле, закрыть вкладку.
6. [API] Изменить расширение файла на диске на jpg, используя API запрос, убедиться, что получен ответ с кодом 201.
7. [UI] Не обновляя страницу убедиться, что расширение файла изменилось.
8. [API] Загрузить изображение с тем же именем файла, что и измененный в предыдущем шаге с заменой, получен код ответа 201.
9. [UI] Открыть изображение, убедиться, что изображение соответствует загруженному в предыдущем шаге. Закрыть изображение.
10. [UI] Перетащить файл с изображением в корзину.
11. [API] С помощью API запроса убедиться, что файл из предыдущего шага находится в корзине.
12. [API] Через запрос к API восстановить файл из предыдущего шага из корзины.
13. [UI] Не обновляя страницу убедиться, что изображение вновь присутствует на диске.
14. [API] Используя запрос к API безвозвратно удалить изображение из Диска, убедиться, что получен ответ с кодом 204.
15. [UI] Не обновляя страницу убедиться, что изображение отсутствует на диске.

## Результаты запуска
- **Логи:** `logs/`