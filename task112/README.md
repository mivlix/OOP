# Task 1.1.2 — Консольный блэкджек

Для запуска нужен JDK 21. Откройте каталог `task112` в IntelliJ IDEA как проект Gradle
и запустите `ru.nsu.mivlix.BlackjackGame`. В PowerShell из этой папки можно выполнить

```powershell
.\gradlew.bat --console=plain run
```

Команда `1` берёт карту, `0` завершает ход. После раунда `1` начинает следующий,
а `0` завершает игру. Счёт выводится в порядке «игрок, дилер».

Каждый раунд начинается со свежей перемешанной колоды. Количество колод задаёт
`NUMBER_OF_DECKS` в `BlackjackGame`. При двух блэкджеках или равенстве очков
объявляется ничья. Дилер останавливается на любых 17 очках, включая туза с шестёркой.

## Проверка

```powershell
.\gradlew.bat test jacocoTestReport javadoc
```

В Linux и macOS используйте `./gradlew` вместо `.\gradlew.bat`.
Отчёт о покрытии находится в `build/reports/jacoco/test/html/index.html`.
