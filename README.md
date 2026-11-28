# Java Swing Lab Suite (9 Programs)

## Project Structure
- `src/common/LabOutput.java` — Output interface streaming text to the Swing console
- `src/gui/LabLauncherGUI.java` — Main Swing `JFrame` with 9 buttons and output console
- `src/lab1/Point2DDemo.java` — 2D Plane Points (constructor overloading, `move`, `add`, `display`)
- `src/lab2/EmployeePaySlipDemo.java` — `Employee` inheritance & pay slips (`Professor`, `AssociateProfessor`, `AssistantProfessor`)
- `src/lab3/ShapePolymorphismDemo.java` — Abstract `Shape` polymorphism (`Rectangle`, `Triangle`, `Circle`)
- `src/lab4/pkg1/` & `src/lab4/pkg2/` — Access specifiers (`private`, `default`, `protected`, `public`) across same & different packages
- `src/lab5/ResizableDemo.java` — `Resizable` interface & `Rectangle` implementation
- `src/lab6/JobApplicationDemo.java` — Custom exceptions (`TooEarlyToApply`, `TooLateToApply`) with `try/catch/throw/throws/finally`
- `src/lab7/MultiThreadDemo.java` — 3 threads: random integer every 1s, square (even), cube (odd)
- `src/lab8/ProducerConsumerDemo.java` — Producer-Consumer using `synchronized`, `wait()`, `notifyAll()`
- `src/lab9/ElectricityBillDemo.java` — File I/O (`eb_consumers.txt`) & Domestic/Commercial tariff bill calculation

## How to Compile and Run (JDK 8+)

### Linux / macOS
```bash
mkdir -p bin
find src -name "*.java" > sources.txt
javac -d bin @sources.txt
java -cp bin gui.LabLauncherGUI
```

### Windows (PowerShell)
```powershell
Set-Location "D:\JAVA open ended"
New-Item -ItemType Directory -Force -Path bin
Get-ChildItem -LiteralPath src -Recurse -Filter *.java |
    ForEach-Object { $_.FullName.Substring((Get-Location).Path.Length + 1) } |
    Set-Content -Encoding ascii sources.txt
javac -encoding UTF-8 -d bin @sources.txt
java -cp bin gui.LabLauncherGUI
```
