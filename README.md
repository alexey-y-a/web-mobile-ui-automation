# Web & Mobile UI Automation

Проект автоматизированного UI-тестирования веб-сайта Project Gutenberg и Android-приложения Wikipedia.

## Стек

- Java 17+
- Maven
- Selenium WebDriver
- TestNG
- Appium Java Client
- WebDriverManager
- Page Object Model

## Тестовые сценарии

### Веб-сайт Project Gutenberg

- открытие главной страницы и проверка основных элементов;
- быстрый поиск книги и проверка результатов;
- поиск с разными запросами через DataProvider;
- поиск несуществующей книги и проверка сообщения об отсутствии результатов;
- открытие книги из результатов поиска и проверка названия, автора и блока скачивания;
- переход по категориям каталога и проверка страницы категории.

### Android-приложение Wikipedia

- запуск приложения и проверка главного экрана;
- поиск статьи и проверка списка результатов;
- открытие статьи и проверка заголовка;
- прокрутка статьи до заданного раздела;
- смена языка статьи и проверка заголовка.

## Планируемая структура

```text
src/test/java/com/alexey/automation/
├── config/
├── drivers/
├── listeners/
├── pages/
│   ├── mobile/
│   └── web/
├── tests/
│   ├── mobile/
│   └── web/
└── utils/
src/test/resources/
├── config.properties
├── testng-mobile.xml
└── testng-web.xml
```

## Требования

- JDK 17 или новее
- Maven 3.9 или новее
- Google Chrome
- Android Studio, Android SDK и эмулятор для мобильных тестов
- Appium Server с драйвером UiAutomator2 для мобильных тестов
- доступ в интернет

## Статус

- Шаг: `step_001`. Создан каркас репозитория, добавлены `README.md` и `.gitignore`
- Шаг: `step_002`. Добавлены Maven-каркас, зависимости, `config.properties` и класс `ConfigReader`.
- Шаг: `step_003`. Добавлены фабрика WebDriver, базовый веб-тест, Base Page, Home Page, smoke-тест главной страницы и закреплена версия Surefire для TestNG-сьютов.
- Шаг: `step_004`. Добавлены поиск на главной странице, Page Object результатов поиска, позитивные и негативные сценарии поиска через DataProvider.
