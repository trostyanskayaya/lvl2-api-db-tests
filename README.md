## e.trostyanskaya
# corporate-framework-task

## Задание - Userinterface. Corporate Framework.
Тестирование сайта [User Inyerface](https://userinyerface.com/)

## Технологии

- Java 21
- Maven 3.8+
- Aquality Selenium 4.4.0
- TestNG 7.10.2
- Log4J2

## Структура проекта

Проект состоит из одного Maven-модуля: **userinyerface**.

- `main/java/pages` - AvatarAndInterestsForm, BaseForm, CookiesForm, HomePage, MainForm, PersonalDetailsForm, HelpForm, TimerForm
- `main/java/utils` - RandomUtil, StringUtil
- `main/java/utils/readers` - ConfigReader, TestDataReader
- `main/java/models` - UserData
- `test/java/base` - TestBase
- `test/java/tests` - CookiesTest, FillOutAndOpenNextCardTest, HideHelpFormTest, TimerTest
- `test/resources` - settings.json, testdata.json, log4j2.xml
- `test/resources/images` - avatar.png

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

**Google Chrome** актуальной версии.

## Установка и запуск

**1. Клонировать репозиторий и перейти в ветку:**
```bash
git clone https://github.com/tquality-education/e.trostyanskaya.git
git checkout corporate-framework-task
cd userinyerface
```

**2. Собрать проект:**
```bash
mvn clean install -DskipTests
```

**3. Запустить все тесты:**
```bash
mvn test
```

**4. Запустить конкретный тест: (например, FillOutAndOpenNextCardTest) **
```bash
mvn test -Dtest=FillOutAndOpenNextCardTest
```

## Конфигурация
Файл `src/test/resources/settings.json`:
```json
{
  "browserName": "chrome",
  "baseUrl": "https://userinyerface.com/",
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
    "language": "ru"
  }
}
```

Файл `src/test/resources/testdata.json`:
```json
{
  "emailLength": 8,
  "passwordMinLength": 10,
  "trapsInterests": "interest_selectall,interest_unselectall",
  "trapsDomains": "other",
  "avatarPath" : "images/avatar.png",
  "timerValue": "00:00:00"
}
```

## Тест-кейсы
- Test case 1. FillOutAndOpenNextCardTest - Переходы по карточкам: заполнение формы регистрации, загрузка аватара и выбор интересов
- Test case 2. CookiesTest - принятие cookies
- Test case 3. HideHelpFormTest - скрытие формы помощи
- Test case 4. TimerTest - проверка корректности запуска таймера

## Результаты запуска
- **Логи:** `logs/`