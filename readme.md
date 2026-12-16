# Java Template Repository

## Основні команди

### Compile

```bash
mvn compile
```

### Clean

```bash
mvn clean
```

### Test

```bash
mvn test
```

### Reformat code

```bash
mvn spotless:apply
```

### Check formatting

```bash
mvn spotless:check
```

## Як запустити

1. Перевірте, чи встановлені в системі **Java** та **Maven**.
2. Відкрийте термінал у кореневій директорії проєкту.
3. Завантажте необхідні залежності та виконайте збірку:

```bash
mvn clean install
```

4. Запустіть перевірку тестів:

```bash
mvn test
```

## Вимоги

* Java Development Kit (JDK) 17 або новішої версії
* Apache Maven 3.8+
* Git

## Інструкція для запуску тестів

Щоб запустити всі модульні тести проєкту одночасно, виконайте команду `mvn test`.

Для запуску тестів окремої практичної роботи (наприклад, №13) скористайтеся командою:

```bash
mvn "-Dtest=homework.h13.T1Test,homework.h13.T2Test" test
```

Після завершення роботи Maven виведе звіт із кількістю виконаних тестів, помилок та загальним статусом збірки.
