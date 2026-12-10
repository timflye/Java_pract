# MemberProject с JUnit 5

## Требования
- JDK 17 или новее
- Apache Maven
- Visual Studio Code
- Расширения VS Code: Extension Pack for Java и Maven for Java

## Запуск тестов в терминале VS Code
Откройте корневую папку проекта (там, где находится pom.xml), затем выполните:

```bash
mvn test
```

## Запуск через интерфейс VS Code
1. Откройте папку проекта в VS Code.
2. Дождитесь импорта Maven-проекта.
3. Откройте `src/test/java/MemberProjectTest.java`.
4. Используйте ссылки Run Test / Debug Test над тестовым классом или методами.
5. Либо откройте панель Testing и запустите все тесты.

## Запуск основной программы
В терминале из корневой папки:

```bash
mvn compile
```

Затем можно запустить `App.java` через Run в редакторе VS Code.
