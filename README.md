---

# Утилита для фильтрации содержимого файла по типам

При запуске утилиты в командной строке подается несколько файлов, содержащих в
перемешку целые числа, строки и вещественные числа.

Задача утилиты записать разные типы данных в разные файлы. Целые числа в один
выходной файл, вещественные в другой, строки в третий.

---

## Опции утилиты

* -p задает префикс имен выходных файлов
* -o задает вывод в файлы
* -a режим добавления в существующие файлы
* -s Краткая статистика содержит только количество элементов, записанных в исходящие файлы
* -f Полная статистика для чисел дополнительно содержит минимальное и максимальное значения, сумма и среднее, размер
  самой короткой строки и самой длинной


##  Стек технологий проекта

```
Java 21
система сборки: Maven 4.0.0-alpha-10
Парсинг агруметов: picocli
maven-shade-plugin
Checkstyle

<dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <version>1.18.36</version>
            <scope>provided</scope>
        </dependency>

        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-api</artifactId>
            <version>2.0.13</version>
        </dependency>

        <dependency>
            <groupId>ch.qos.logback</groupId>
            <artifactId>logback-classic</artifactId>
            <version>1.5.18</version>
            <scope>compile</scope>
        </dependency>

        <dependency>
            <groupId>info.picocli</groupId>
            <artifactId>picocli</artifactId>
            <version>4.7.7</version>
        </dependency>

        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter-api</artifactId>
            <version>5.13.3</version>
            <scope>test</scope>
        </dependency>

        <dependency>
            <groupId>org.apache.commons</groupId>
            <artifactId>commons-lang3</artifactId>
            <version>3.18.0</version>
        </dependency>

        <dependency>
            <groupId>org.apache.commons</groupId>
            <artifactId>commons-collections4</artifactId>
            <version>4.4</version>
        </dependency>

```

---

##  Запуск

1. **Склонировать проект**

```bash
git clone https://github.com/spaceCell/file-filter-service.git

cd file-filter-service
```

2. **Сборка проекта**

```bash
mvn clean package
```

3. **Запуск утилиты**

```
java -jar util.jar [-p -o -a -s -f] example.txt example.txt
```

---
