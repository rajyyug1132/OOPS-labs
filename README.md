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

The Word write-ups (question, code, jGRASP output) are in `docs/`.

## Running in jGRASP
- **Labs 1, 2, 3a, 3b:** open `ProgramN.java`, then use **Build → Compile** and **Build → Run**.
- **Lab 4:** keep the folder layout as it is (`transaction/Account.java`, `reports/TransactionReport.java`). Compile those two files first, then compile and run `Program4.java`.
- **Lab 5:** open the `Program5` folder. Compile `SeatAlreadyBookedException.java`, then `Reservation.java`, then compile and run `Program5.java`.
- **Lab 1** reads its input from the keyboard (number of students, then each USN and name).
