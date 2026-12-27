# auto-tests

Итоговый проект курса «Тестирование сервисов и приложений» (PJ) содержит
автотесты русской Википедии.

[Описание четырех сценариев](docs/web-test-cases.md) содержит шаги и ожидаемые результаты веб-тестов в браузере.
[Описание трех сценариев](docs/mobile-test-cases.md) содержит шаги и ожидаемые результаты мобильных тестов в приложении
телефона.

## Веб-тесты тесты Wikipedia в браузере

Требуемый стек:

- JDK 21 или новее с поддержкой компиляции для Java 21,
- Apache Maven,
- Google Chrome с доступом к графическому интерфейсу.

Веб-тесты проходили на macOS 15.7.5 (Apple Silicon) в Chrome 159 с JDK 25 и Maven 3.9.12.

Веб-набор проверяет открытие заглавной страницы,
поиск существующей и отсутствующей статьи и переход между статьями.

Все команды приведены для запуска из корня репозитория.

1. Команда очищает предыдущие результаты, запускает Checkstyle и выполняет веб-тесты.
   Maven по умолчанию выбирает [веб-набор TestNG](src/test/resources/testng-web.xml).

   ```bash
   mvn clean verify
   ```

2. При успешной сборке в консоли должен быть следующий вывод:

   ```text
   Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
   BUILD SUCCESS
   ```

   TestNG выполняет WEB-02 отдельно для запросов «Марс», «Венера» и «Юпитер».
   Поэтому четыре сценария дают шесть запусков.

## Мобильные тесты Wikipedia на Android

[Три мобильных сценария](docs/mobile-test-cases.md) проверяют главный экран, поиск и открытие статьи.
Тесты были проверены на Samsung Galaxy S23 Ultra с Android 17 и Wikipedia версии `50626-r-2026-12-16`.

### 1. Подготовка локального окружения

Инструкция рассчитана на macOS и Zsh. Для мобильного набора нужны JDK и Maven тех же версий,
что и для веб-тестов. Во время разработки в локальном окружении были установлены Node.js 26.13.1 и npm 12.2.3.

В [Android Studio](https://developer.android.com/studio) необходимо открыть **More Actions → SDK Manager**
и установить следующие инструменты:

- Android SDK Platform 37,
- Android SDK Platform-Tools,
- Android SDK Build-Tools 36.0.0,
- Android SDK Command-line Tools.

Следующие команды настраивают [переменные окружения](https://developer.android.com/tools/variables)
для стандартного расположения SDK. Если поле **Android SDK Location** содержит другой путь,
пользователь указывает его в `ANDROID_HOME`.

```bash
export JAVA_HOME=$(/usr/libexec/java_home)
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/platform-tools:$ANDROID_HOME/cmdline-tools/latest/bin:$PATH"
```

Команды для установки сервера Appium
и [драйвер UiAutomator2](https://appium.io/docs/en/latest/quickstart/uiauto2-driver/) и проверки окружения:

```bash
npm install -g appium@4.1.0
appium driver install uiautomator2@10.12.4
appium driver doctor uiautomator2
```

Об успешной диагностике свидетельствует сообщение в консоли `0 required fixes needed`.

### 2. Подключение телефона и установка Wikipedia

1. Включить [отладку по USB](https://developer.android.com/studio/run/device), подключить разблокированный телефон к
   компьютеру и подтвердить разрешение на отладку.
2. Команда `adb devices` должна показать одно устройство со статусом `device`.
3.

Скачать [APK Wikipedia с сервера Wikimedia](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-50626-r-2026-12-16.apk),
если приложение не установлено:

```bash
adb install "$HOME/Downloads/wikipedia-50626-r-2026-12-16.apk"
```

4. Открыть Wikipedia, выбрать русский язык интерфейса и поиска,
   закрыть подсказки, если они появились, и вернуться на вкладку «Главная».
   Во время тестов телефон должен оставаться разблокированным с доступом к интернету.

### 3. Запуск мобильного набора

В терминале, где были настроены переменные окружения, необходимо запустить локальный сервер:

```bash
appium server --address 127.0.0.1 --port 4723
```

Когда [сервер Appium](http://127.0.0.1:4723/status) возвращает `"ready": true`, открыть второй терминал в корне
репозитория и запустить
[мобильный набор TestNG](src/test/resources/testng-mobile.xml):

```bash
mvn clean verify -Dsuite=mobile
```

Appium перезапускает Wikipedia перед каждым тестом и закрывает приложение после него.
Данные приложения сохраняются, поэтому тестовые запросы могут остаться в истории поиска.

При успешном запуске Maven выводит следующие строки:

```text
Tests run: 3, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Отчеты

TestNG сохраняет результаты последнего запуска в `target/surefire-reports/index.html`.
Команда `mvn clean` удаляет предыдущие отчеты.

## Настройки

[Файл конфигурации](src/test/resources/config.properties) задает начальный адрес (`base.url`), ожидаемый домен
(`domain`) и время явного ожидания в секундах (`timeout`). По умолчанию Selenium ожидает выполнения каждого условия до
10 секунд.

Для Android параметр `appium.url` задает адрес сервера (`http://127.0.0.1:4723`),
`android.app.package` задает пакет (`org.wikipedia`), `android.app.activity` задает стартовый экран
(`.main.MainActivity`).

Системные свойства Java имеют приоритет над настройками файла. Например, следующая команда
увеличивает время ожидания до 15 секунд для одного запуска веб-тестов:

```bash
mvn test -Dtimeout=15
```

## Зависимости, использованные в проекте

[Конфигурация Maven](pom.xml) определяет версии библиотек и плагинов.

| Инструмент         | Назначение                                                              |
|--------------------|-------------------------------------------------------------------------|
| Selenium WebDriver | Библиотека управляет браузером.                                         |
| WebDriverManager   | Библиотека настраивает ChromeDriver.                                    |
| TestNG             | Фреймворк запускает тесты с заданными наборами данных.                  |
| AssertJ            | Библиотека сравнивает фактические результаты с ожидаемыми.              |
| Maven Surefire     | Плагин запускает TestNG в составе сборки Maven.                         |
| Checkstyle         | Инструмент проверяет код по [правилам проекта](checkstyle.xml).         |
| Appium Java Client | Библиотека позволяет управлять Android-приложением через сервер Appium. |
