# OOPS labs

Java OOP lab programs by **Yyug Mohapatro**, written and run in jGRASP.

| Lab | Topic | Folder |
|---|---|---|
| 1 | Class `Student` with accept and display | `Program1/` |
| 2 | Class `Book`: constructor, overloaded `search()`, `costlier()`, static count | `Program2/` |
| 3a | Abstract class `EnergySource` and dynamic method dispatch | `Program3a/` |
| 3b | Interface `ParkingCharge` and runtime polymorphism | `Program3b/` |
| 4 | Packages `transaction` and `reports` | `Program4/` |
| 5 | Railway reservation: custom exception, multiple catch blocks, finally | `Program5/` |
| 6 | Open ended exercises: user-defined exceptions (attendance, loan, marks, age) | `Program6/` |
| 8 | Student email string operations (length, username, domain, replace, trim, compare) | `Program8/` |
| 9 | Bus reservation: race condition without and with `synchronized` | `Program9/` |
| 10 | Online exam results: `enum Result`, autoboxing and unboxing | `Program10/` |
| 11 | Hospital patient records: generic class `PatientRecord<T1, T2>`, `BufferedReader` input | `Program11/` |
| 12a | Bus route management with `LinkedList` | `Program12a/` |
| 12b | College placement registration with `ArrayList`, `HashMap` and `Iterator` | `Program12b/` |

The Word write-ups (question, code, jGRASP output) are in `docs/`.

The soft copy of all programs with output (name and USN at the end of every output) is `Java_Lab_Programs_1BM25CS321.pdf`.

**USN:** 1BM25CS321

## Running in jGRASP
- **Labs 1, 2, 3a, 3b:** open `ProgramN.java`, then use **Build → Compile** and **Build → Run**.
- **Lab 4:** keep the folder layout as it is (`transaction/Account.java`, `reports/TransactionReport.java`). Compile those two files first, then compile and run `Program4.java`.
- **Lab 5:** open the `Program5` folder. Compile `SeatAlreadyBookedException.java`, then `Reservation.java`, then compile and run `Program5.java`.
- **Labs 6, 8 to 12b:** open `ProgramN.java`, then use **Build → Compile** and **Build → Run**.
- Every program prints name and USN at the end of the output.
- **Lab 1** reads its input from the keyboard (number of students, then each USN and name).
- **Labs 8, 10, 11, 12a, 12b** read input from the keyboard; 12a and 12b are menu driven. Lab 9 needs no input.
