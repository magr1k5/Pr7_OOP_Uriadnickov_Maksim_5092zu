# Pr7_OOP_Uriadnickov_Maksim_5092zu

Практическая работа 7 по Java, вариант 3.

Игровой движок: адаптеры ввода и наблюдатели для контроллеров.

## Запуск

Нужен JDK 17 или новее. В IntelliJ IDEA отметьте `src` как Sources Root и запустите `Main`.

Из PowerShell в папке проекта

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem src -Recurse -Filter *.java
javac -encoding UTF-8 --release 17 -d out $files.FullName
java -cp out Main
```
