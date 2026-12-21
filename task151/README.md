# Task 1.5.1 — Генератор Markdown

Библиотека для Java 21 создаёт документы в формате GitHub Flavored Markdown.
Основной код не требует внешних зависимостей.

## Сборка

В каталоге `task151` выполните `.\gradlew.bat build jacocoTestReport javadoc` в PowerShell
или `./gradlew build jacocoTestReport javadoc` в Linux и macOS. При первой сборке нужен
доступ к сети для скачивания Gradle и тестовых зависимостей.

- Библиотека собирается в `build/libs/task151-1.0-SNAPSHOT.jar`.
- Результаты тестов находятся в `build/reports/tests/test/index.html`.
- Отчёт JaCoCo находится в `build/reports/jacoco/test/html/index.html`.
- Документация находится в `build/docs/javadoc/index.html`.

## Таблица из условия

Чтобы результат можно было воспроизвести, в примере заданы пять чисел.
Для случайного заполнения замените `values[i]` на `(int) (Math.random() * 10)`.

```java
import ru.nsu.mivlix.Table;
import ru.nsu.mivlix.Text;

public class Example {
    public static void main(String[] args) {
        Table.Builder tableBuilder = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random");

        int[] values = {8, 2, 3, 6, 3};
        for (int i = 0; i < values.length; i++) {
            int value = values[i];
            if (value > 5) {
                tableBuilder.addRow(i + 1, new Text.Bold(String.valueOf(value)));
            } else {
                tableBuilder.addRow(i + 1, value);
            }
        }
        System.out.println(tableBuilder.build());
    }
}
```

```markdown
| Index | Random |
| -----:| ------ |
| 1 | **8** |
| 2 | 2 |
| 3 | 3 |
| 4 | **6** |
| 5 | 3 |
```

Первая строка становится заголовком. `withRowLimit(n)` учитывает заголовок и строки
данных. Разделитель генерируется автоматически и в лимит не входит. При превышении
лимита `addRow` выбрасывает `IllegalStateException`. Если число ячеек в строке или
число выравниваний не совпадает с шириной таблицы, возникает `IllegalArgumentException`.
По умолчанию столбцы выравниваются слева. Для центрирования есть `Table.ALIGN_CENTER`.

## Сборка документа

Все классы находятся в пакете `ru.nsu.mivlix`. Пример для тела метода после импорта классов

```java
MarkdownList items = new MarkdownList.Builder().ordered()
        .addItem("Запустить ", new Text.Code("gradlew test"))
        .addItem(new Link("Отчёт", "reports/index.html"))
        .build();

Document document = new Document.Builder()
        .add(new Heading(1, "Проверка"))
        .add(new Text(new Text.Bold("Итог"), " — ", new Text.Italic("готово")))
        .add(new Quote(new Text.Strike("Черновик")))
        .add(items)
        .add(new Image("Диаграмма", "diagram.png"))
        .add(new Task(true, "Проверить сборку"))
        .add(new CodeBlock("java", "System.out.println(42);"))
        .build();
System.out.println(document.toMarkdown());
```

## Контракт элементов

- `Element.toString()` и `toMarkdown()` возвращают одинаковую строку. Равенство и
  `hashCode()` зависят от конкретного класса и полученной разметки.
- `Inline` объединяет текст, стили, ссылки и изображения. Для вложенного оформления
  передавайте объекты этих классов. Обычные строки экранируются как текст.
- `Document.Builder` разделяет блоки пустыми строками. `MarkdownList.Builder`
  создаёт маркированный список, а метод `ordered()` включает нумерацию.
  Метод `addItem("Заголовок", вложенныйСписок)` добавляет подсписок.
- Каждый вызов `build()` сохраняет независимый результат. Построитель можно использовать повторно.
- Ссылки и изображения кодируют пробелы и скобки в адресах. Выбор допустимых схем URL
  остаётся за вызывающим приложением.
