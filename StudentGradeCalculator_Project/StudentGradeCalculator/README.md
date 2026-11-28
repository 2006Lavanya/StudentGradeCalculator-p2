# Student Grade Calculator

**DecodeLabs Industrial Training Kit – Java Programming, Project 2**

A console application that takes marks (out of 100) for multiple subjects and calculates the total marks, average percentage, grade and Pass/Fail result.

## Features

- Student name and a user-chosen number of subjects
- Marks entered in a loop, so 3 subjects or 300 work the same way
- Total marks (accumulator loop)
- Average percentage using an explicit `(double)` cast, so there is no integer-division truncation
- Grade assigned by an if / else-if logic ladder (strictest condition first)
- Pass / Fail indicator (pass mark: 40%, set by `PASS_PERCENTAGE`)
- Defensive input handling: rejects marks below 0 or above 100 and non-numeric text, then re-prompts
- Clean report card printed with `System.out.printf`

## Grade scale

| Average | Grade |
|---------|-------|
| 90 and above | A |
| 80 – 89.99 | B |
| 70 – 79.99 | C |
| 60 – 69.99 | D |
| Below 60 | F |

## Project structure

```
StudentGradeCalculator/
├── src/
│   └── StudentGradeCalculator.java
├── samples/
│   ├── sample_input.txt
│   └── sample_output.txt
├── run.sh          (Linux / macOS)
├── run.bat         (Windows)
├── .gitignore
└── README.md
```

## Requirements

- JDK 8 or newer (`javac -version` to check)

## How to run

**Linux / macOS**

```bash
chmod +x run.sh
./run.sh
```

**Windows**

```bat
run.bat
```

**Manually**

```bash
mkdir -p out
javac -d out src/StudentGradeCalculator.java
java -cp out StudentGradeCalculator
```

**Try the sample input**

```bash
java -cp out StudentGradeCalculator < samples/sample_input.txt
```

## Design notes (IPO model)

1. **Input:** `java.util.Scanner` reads whole lines and parses them with `Integer.parseInt(...)`, which avoids the `nextInt()` / `nextLine()` buffer trap.
2. **Process:** an accumulator loop sums the marks, the average is calculated with a type cast, and a logic ladder assigns the grade.
3. **Output:** `printf` formats the report, for example `%.2f%%` for the average.

## Ideas for extension

- Subject names instead of numbers
- Per-subject grades
- Refactor into `Student`, `GradeCalculator` and `ReportGenerator` classes (the OOP step from the training kit)
