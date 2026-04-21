# mini-HashMap

Учебная реализация упрощенной `HashMap` на Java.

Проект показывает базовую механику хеш-таблицы:

- вычисление хеша ключа;
- распределение элементов по бакетам;
- разрешение коллизий через связный список;
- обновление значения при повторной вставке того же ключа;
- получение значения по ключу.

## Требования

- JDK 17 или новее;
- Gradle Wrapper уже включен в проект.

## Сборка

Windows:

```powershell
.\gradlew.bat build
```

Linux/macOS:

```bash
./gradlew build
```

## Запуск

Windows:

```powershell
.\gradlew.bat run
```

Linux/macOS:

```bash
./gradlew run
```

## Тесты

Windows:

```powershell
.\gradlew.bat test
```

Linux/macOS:

```bash
./gradlew test
```

## Пример использования

```java
import io.github.savvinpc.minihashmap.MiniHashMap;

MiniHashMap<String, Integer> map = new MiniHashMap<>();

map.put("one", 1);
map.put("two", 2);
map.put("one", 10);

Integer value = map.get("one"); // 10
Integer missing = map.get("missing"); // null
```

## Структура

```text
src/main/java/io/github/savvinpc/minihashmap/
  Main.java
  MiniHashMap.java
```

Основной package:

```java
io.github.savvinpc.minihashmap
```

## Maven coordinates

```kotlin
group = "io.github.savvinpc"
version = "1.0-SNAPSHOT"
```
