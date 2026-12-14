# Student records (console)

A console app to add, list, search, update and delete student records, with a class summary.

## Requirements
Java 17 or newer (`java -version`). No libraries needed.

## Build and run
```
javac -d out src/edvyro/students/*.java
java -cp out edvyro.students.Main
java -cp out edvyro.students.SelfCheck
```

## Sample output
Choose: 1
ID (like S001): S009
Name: Priya
Course (B.Tech, BCA, B.Sc.): B.Tech
Year (1-4): 3
Marks (0-100): 85
Saved S009.

Choose: 1
ID (like S001): S010
Name: Arun
Course (B.Tech, BCA, B.Sc.): BCA
Year (1-4): 2
Marks (0-100): 105
Please type a whole number from 0 to 100.

Choose: 6
Total students: 1
Class average: 85.00
Top three students:
S009 Priya B.Tech 3 85

## Design
- Student: Stores student details such as ID, name, course, year and marks.
- StudentService: Handles adding, listing, searching, updating, deleting and summarizing student records.
- ConsoleApp: Displays the menu, accepts user input and prints results.
- Main: Starts the application.
- ValidationException: Handles invalid student data.

Bad input is handled using input validation. Invalid IDs, names, courses, years and marks are rejected with clear error messages. The program does not crash for invalid whole-number input.
## What I would add next
- Save student records permanently using a file or database.
- Add a graphical user interface.
- Export student records to CSV.