## Запуск тестов

- Chrome (по умолчанию):
```bash
mvn clean test
```
- Firefox:
```bash
mvn clean test -Dbrowser=firefox
```
- С указанием стенда:
```bash
mvn clean test -DbaseUrl=https://qa.stellarburgers.site
```
## Allure отчет

- Сформировать и открыть отчет:
```bash
mvn allure:serve 
```