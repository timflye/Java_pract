# Инструменты качества кода

В проекте используются:

1. Spotless с Google Java Format для единообразного форматирования исходного кода.
2. Checkstyle для базовой статической проверки файлов Java.
3. JUnit 5 для автоматических модульных тестов.

Команды:

```bash
mvn spotless:apply
mvn spotless:check
mvn checkstyle:check
mvn test
```
