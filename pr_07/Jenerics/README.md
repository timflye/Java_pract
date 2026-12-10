# Практическая работа №7. Вариант 5 - Банк

## Реализовано
- `Stack<T>` - обобщённый стек с операциями `push`, `pop`, `peek`.
- `BubbleSort.sort(T[])` - обобщённая сортировка пузырьком.
- `Pair<A, B>` с фабричным методом `of`.
- `BankAccount` - банковский счёт, сравнение по балансу.
- PECS: `pushAll(Iterable<? extends T>)` и `popAllTo(Collection<? super T>)`.
- `pop()` пустого стека выбрасывает `NoSuchElementException`.

## Запуск в VS Code
Откройте папку проекта, в которой лежит `pom.xml`, затем выполните:

```powershell
mvn test
```

Для запуска демонстрационной программы:

```powershell
mvn package
java -cp target/classes App
```

## Тесты
JUnit 5 проверяет стек на `Integer` и `String`, пустой стек, PECS-методы,
сортировку чисел, строк и банковских счетов, фабричный метод Pair и сравнение счетов.
