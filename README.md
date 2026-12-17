# Web & Mobile UI Automation

Проект автоматизированного UI-тестирования веб-сайта Project Gutenberg и Android-приложения Wikipedia.

## Стек

- Java 17+
- Maven
- Selenium WebDriver
- TestNG
- Appium Java Client
- WebDriverManager
- Appium Server и драйвер UiAutomator2
- Page Object Model

## Покрытие

### Веб-сайт Project Gutenberg

| Сценарий | Проверка | Тест |
|---|---|---|
| Главная страница | заголовок, логотип, строка поиска, ссылка Main Categories | `HomePageTest` |
| Поиск | `Pride and Prejudice`, `Frankenstein`, `Moby Dick`, `Sherlock Holmes`, сообщение `No records found.` | `SearchTest` |
| Книга | открытие из результатов поиска, заголовок, автор, раздел `Download for free` | `BookPageTest` |
| Категории | `Main Categories` -> `British Literature`, список книг категории | `CatalogNavigationTest` |

### Android-приложение Wikipedia

| Сценарий | Проверка | Тест |
|---|---|---|
| Запуск | главный экран и вкладки Home и Search | `MobileSmokeTest` |
| Поиск | поиск статьи Appium и наличие результата | `MobileSearchTest` |
| Статья | открытие статьи, заголовок и описание | `MobileArticleTest` |
| Прокрутка | прокрутка статьи до раздела `References` | `MobileScrollTest` |
| Язык | переключение на `Español`, проверка испанского содержимого | `MobileLanguageTest` |

Всего 13 тестов: 8 веб-тестов и 5 мобильных.

## Требования

- JDK 17 или новее
- Maven 3.9 или новее
- Google Chrome
- Доступ в интернет
- Node.js и npm для Appium
- Android SDK command-line tools, эмулятор и AVD
- Appium Server с драйвером UiAutomator2 для мобильных тестов
- APK Wikipedia `org.wikipedia` для мобильных тестов

Для веб-тестов Appium и Android-эмулятор не нужны.

## Быстрый старт

Веб-тесты:

```bash
mvn test -Pweb -Dweb.headless=true
```

Мобильные тесты при запущенных Appium Server и эмуляторе:

```bash
mvn test -Pmobile
```

Все тесты:

```bash
mvn test -Pall -Dweb.headless=true
```

При первом запуске Maven загружает зависимости, а WebDriverManager подбирает ChromeDriver под установленный Chrome.

Отчёт после запуска:

```bash
open -a "Google Chrome" target/surefire-reports/emailable-report.html
```

## Веб-тесты

Веб-тесты не требуют Appium и Android-эмулятора:

```bash
mvn test -Pweb -Dweb.headless=true
```

Параметр `-Dweb.headless=true` запускает Chrome без окна. Если убрать его, браузер откроется видимым. По умолчанию в `config.properties` установлено `web.headless=false`.

Ожидаемый результат: 8 тестов, 0 ошибок.

Page Object классы находятся в `src/test/java/com/alexey/automation/pages/web`:

- `HomePage`
- `SearchResultsPage`
- `BookPage`
- `CategoriesPage`
- `BookshelfPage`

## Мобильные тесты

Для мобильных тестов нужны Android SDK, AVD, Appium Server и APK Wikipedia.

### 1. Android SDK и AVD

Переменные окружения для macOS:

```bash
export ANDROID_HOME="$HOME/Library/Android/sdk"
export ANDROID_SDK_ROOT="$ANDROID_HOME"
export PATH="$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH"
```

Установка пакетов:

```bash
sdkmanager --licenses
sdkmanager "platform-tools" "emulator" "platforms;android-35" \
  "system-images;android-35;google_apis;arm64-v8a"
```

Создание AVD:

```bash
avdmanager create avd -n Pixel_7_API_35 \
  -k "system-images;android-35;google_apis;arm64-v8a" --device pixel_7
```

Для Apple Silicon используется образ `arm64-v8a`. Для Intel Mac нужен образ `x86_64`.

### 2. APK Wikipedia

APK можно взять из F-Droid:

```bash
curl -L -o /tmp/org.wikipedia_50622.apk https://f-droid.org/repo/org.wikipedia_50622.apk
adb install -r /tmp/org.wikipedia_50622.apk
```

Проверка пакета:

```bash
adb shell pm list packages | grep org.wikipedia
```

### 3. Appium Server

Установка Appium и драйвера:

```bash
npm install -g appium
appium driver install uiautomator2
```

Запуск сервера в отдельном терминале:

```bash
appium --address 127.0.0.1 --port 4723
```

Проверка:

```bash
curl http://127.0.0.1:4723/status
```

В ответе должно быть `"ready":true`.

### 4. Эмулятор

Запуск AVD в отдельном терминале:

```bash
emulator -avd Pixel_7_API_35
```

Проверка подключения:

```bash
adb devices
```

Должно быть устройство `emulator-5554`.

### 5. Запуск тестов

```bash
mvn test -Pmobile
```

Ожидаемый результат: 5 тестов, 0 ошибок.

Тесты используют `mobile.no.reset=false`, поэтому перед каждой сессией данные Wikipedia очищаются. Онбординг и промо-окно поиска обрабатываются автоматически.

## Структура проекта

```text
src/test/java/com/alexey/automation/
├── config/
│   └── ConfigReader.java
├── drivers/
│   ├── MobileDriverFactory.java
│   └── WebDriverFactory.java
├── listeners/
│   ├── MobileTestListener.java
│   └── WebTestListener.java
├── pages/
│   ├── mobile/
│   │   ├── ArticleScreen.java
│   │   ├── BaseMobilePage.java
│   │   ├── LanguagesScreen.java
│   │   ├── MainScreen.java
│   │   └── SearchScreen.java
│   └── web/
│       ├── BasePage.java
│       ├── BookPage.java
│       ├── BookshelfPage.java
│       ├── CategoriesPage.java
│       ├── HomePage.java
│       └── SearchResultsPage.java
├── tests/
│   ├── mobile/
│   │   ├── BaseMobileTest.java
│   │   ├── MobileArticleTest.java
│   │   ├── MobileLanguageTest.java
│   │   ├── MobileScrollTest.java
│   │   ├── MobileSearchTest.java
│   │   └── MobileSmokeTest.java
│   └── web/
│       ├── BaseWebTest.java
│       ├── BookPageTest.java
│       ├── CatalogNavigationTest.java
│       ├── HomePageTest.java
│       └── SearchTest.java
└── utils/
    └── ScreenshotUtils.java

src/test/resources/
├── config.properties
├── testng-all.xml
├── testng-mobile.xml
└── testng-web.xml

docs/images/
├── mobile-testng-report.png
└── web-testng-report.png
```

## Конфигурация

Файл: `src/test/resources/config.properties`.

| Параметр | Назначение |
|---|---|
| `web.base.url` | Базовый URL Project Gutenberg |
| `web.browser` | Браузер, `chrome` или `firefox` |
| `web.headless` | Запуск браузера без окна |
| `web.timeout.seconds` | Таймаут явных ожиданий веб-тестов |
| `appium.server.url` | Адрес Appium Server |
| `mobile.platform.name` | Платформа, `Android` |
| `mobile.automation.name` | Драйвер, `UiAutomator2` |
| `mobile.device.name` | Имя AVD |
| `mobile.platform.version` | Версия Android |
| `mobile.app.package` | Пакет Wikipedia, `org.wikipedia` |
| `mobile.app.activity` | Стартовая Activity Wikipedia |
| `mobile.no.reset` | Сохранять или сбрасывать состояние приложения |
| `mobile.timeout.seconds` | Таймаут ожиданий и команд Appium |

Системное свойство Java имеет приоритет над файлом:

```bash
mvn test -Pweb -Dweb.headless=true
```

## Отчёты

После запуска тестов отчёт формируется в:

```text
target/surefire-reports/emailable-report.html
target/surefire-reports/index.html
```

При падении веб- или мобильного теста скриншот сохраняется в `target/screenshots/`.

### Веб-тесты

![Отчёт TestNG по веб-тестам](docs/images/web-testng-report.png)

### Мобильные тесты

![Отчёт TestNG по мобильным тестам](docs/images/mobile-testng-report.png)

## Проверенное окружение

- macOS 27.2.1, Apple Silicon (arm64)
- JDK 17+
- Maven 3.10.3
- Google Chrome 159
- Android 15, API 35
- AVD `Pixel_7_API_35`
- Appium Server 4.1.0
- UiAutomator2 10.8.6
- Wikipedia `org.wikipedia` r/50622-r-2026-12-02

Последний полный прогон: 13 тестов, 0 ошибок.

## Возможные проблемы

- `EADDRINUSE` на порту `4723`: Appium Server уже запущен. Не запускай второй экземпляр или останови старый через `lsof -nP -iTCP:4723 -sTCP:LISTEN` и `kill <PID>`.
- `Connection refused` на `127.0.0.1:4723`: Appium Server не запущен.
- `No devices`: эмулятор не запущен или ещё не загрузился. Проверь `adb devices`.
- `System UI isn't responding`: нажми `Wait` в эмуляторе. Если диалог повторяется, перезапусти AVD.
- Предупреждение Appium о `aapt2`: не влияет на тесты. Для его устранения можно установить `build-tools;35.0.0`.

## Статус

- Шаг: `step_001`. Создан каркас репозитория, добавлены `README.md` и `.gitignore`
- Шаг: `step_002`. Добавлены Maven-каркас, зависимости, `config.properties` и класс `ConfigReader`.
- Шаг: `step_003`. Добавлены фабрика WebDriver, базовый веб-тест, Base Page, Home Page, smoke-тест главной страницы и закреплена версия Surefire для TestNG-сьютов.
- Шаг: `step_004`. Добавлены поиск на главной странице, Page Object результатов поиска, позитивные и негативные сценарии поиска через DataProvider.
- Шаг: `step_005`. Добавлены страница книги, страницы категорий и книжной полки, переходы из результатов поиска и главного меню.
- Шаг: `step_006`. Добавлены TestNG-сьют для веб-тестов, Maven-профиль `web` и сохранение скриншота при падении теста.
- Шаг: `step_007`. Добавлены Appium-драйвер, базовый мобильный тест, Main Screen, smoke-тест запуска Wikipedia и Maven-профиль `mobile`.
- Шаг: `step_008`. Добавлены экран поиска Wikipedia, переход из главного экрана и тест поиска статьи Appium.
- Шаг: `step_009`. Добавлены открытие статьи, проверка заголовка и прокрутка до раздела References.
- Шаг: `step_010`. Добавлены выбор языка статьи и проверка испанского содержимого.
- Шаг: `step_011`. Добавлены общий TestNG-сьют, Maven-профиль `all` и listener скриншотов для мобильных тестов.
- Шаг: `step_012`. Добавлен полный README с инструкциями запуска, описанием покрытия, конфигурацией и примерами отчётов.
