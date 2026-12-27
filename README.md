# auto-tests

Итоговый проект курса «Тестирование сервисов и приложений» (PJ) содержит
автотесты русской Википедии.

## Веб-тесты Wikipedia

Для запуска нужны JDK 21 или новее с поддержкой компиляции для Java 21,
Apache Maven и Google Chrome с доступом к графическому интерфейсу.

Веб-тесты проходили на macOS 15.7.5 (Apple Silicon) в Chrome 159 с JDK 25 и Maven 3.9.12.

[Четыре веб-сценария](docs/web-test-cases.md) проверяют открытие заглавной страницы,
поиск существующей и отсутствующей статьи и переход между статьями.

### Запуск

1. Открыть терминал в корне репозитория.
2. Запустить сборку с проверкой стиля кода и [веб-набором TestNG](src/test/resources/testng-web.xml).
   Maven выбирает этот набор по умолчанию.

   ```bash
   mvn clean verify
   ```

3. Проверить итоговую сводку в консоли. При успешной сборке Maven выводит следующие строки.

   ```text
   Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
   BUILD SUCCESS
   ```

   TestNG выполняет WEB-02 отдельно для запросов «Марс», «Венера» и «Юпитер».
   Поэтому четыре сценария дают шесть запусков.

## Мобильные тесты Wikipedia на Android

[Три мобильных сценария](docs/mobile-test-cases.md) проверяют главный экран, поиск и открытие статьи.
Тесты прошли на Samsung Galaxy S23 Ultra с Android 17 и Wikipedia версии `50626-r-2026-12-16`.

### 1. Подготовка локального окружения

Инструкция рассчитана на macOS и Zsh. Для мобильного набора нужны те же версии JDK и Maven,
что и для веб-тестов. При разработке использовались Node.js 26.13.1 и npm 12.2.3.

1. Установить Node.js и npm, если они отсутствуют.
2. Открыть **More Actions → SDK Manager** в [Android Studio](https://developer.android.com/studio).
3. Установить Android SDK Platform 37, Android SDK Platform-Tools, Android SDK Build-Tools 36.0.0
   и Android SDK Command-line Tools.
4. Настроить [переменные окружения](https://developer.android.com/tools/variables) в текущем терминале.
   Если путь в поле **Android SDK Location** отличается от стандартного, указать его в `ANDROID_HOME`.

   ```bash
   export JAVA_HOME=$(/usr/libexec/java_home)
   export ANDROID_HOME="$HOME/Library/Android/sdk"
   export PATH="$ANDROID_HOME/platform-tools:$ANDROID_HOME/cmdline-tools/latest/bin:$PATH"
   ```

5. Установить сервер Appium и [драйвер UiAutomator2](https://appium.io/docs/en/latest/quickstart/uiauto2-driver/).

   ```bash
   npm install -g appium@4.1.0
   appium driver install uiautomator2@10.12.4
   ```

6. Проверить окружение с помощью Appium Doctor.

   ```bash
   appium driver doctor uiautomator2
   ```

   При успешной проверке консоль содержит сообщение `0 required fixes needed`.

### 2. Подключение телефона и установка Wikipedia

1. Включить [отладку по USB](https://developer.android.com/studio/run/device) на телефоне.
2. Подключить разблокированный телефон к компьютеру и подтвердить разрешение на отладку.
3. Проверить подключение командой `adb devices`. В списке должно быть одно устройство со статусом `device`.
4. Скачать [APK Wikipedia с сервера Wikimedia](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-50626-r-2026-12-16.apk)
   в каталог загрузок и установить приложение. Если указанная версия уже установлена, пропустить этот шаг.

   ```bash
   adb install "$HOME/Downloads/wikipedia-50626-r-2026-12-16.apk"
   ```

5. Открыть Wikipedia и выбрать русский язык интерфейса и поиска.
6. Закрыть подсказки и экран итогов года, если они появились. Вернуться на вкладку «Главная».

Во время тестов телефон должен оставаться разблокированным с доступом к интернету.

### 3. Запуск мобильного набора

1. Запустить локальный сервер в терминале с настроенными переменными окружения.

   ```bash
   appium server --address 127.0.0.1 --port 4723
   ```

2. Проверить [состояние сервера Appium](http://127.0.0.1:4723/status).
   Значение `"ready": true` означает, что сервер готов принимать подключения.
3. Открыть второй терминал в корне репозитория и запустить [мобильный набор TestNG](src/test/resources/testng-mobile.xml).

   ```bash
   mvn clean verify -Dsuite=mobile
   ```

Appium перезапускает Wikipedia перед каждым тестом и закрывает приложение после него.
Данные приложения сохраняются, поэтому тестовые запросы могут остаться в истории поиска.

При успешном запуске Maven выводит следующие строки.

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

| Параметр Android | Назначение | Значение по умолчанию |
|---|---|---|
| `appium.url` | Адрес сервера Appium | `http://127.0.0.1:4723` |
| `android.app.package` | Пакет приложения | `org.wikipedia` |
| `android.app.activity` | Стартовый компонент | `.main.MainActivity` |

Системные свойства Java имеют приоритет над настройками файла. Например, следующая команда
увеличивает время ожидания до 15 секунд для одного запуска веб-тестов.

```bash
mvn test -Dtimeout=15
```

## Зависимости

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
