# Library System Pro

A desktop library management system built with **Java Swing** and **MySQL**, using the **MVC** (Model–View–Controller) pattern. Students borrow and return books, while admins manage the collection, members and loans and view reports.

Year 2, Semester 1 group project (5 members) · Bachelor of Computer Science (Software Development), UTeM

**My role: member management.** I built the module where admins view all students and their trust scores, edit a student's details and login, and delete accounts safely (blocked while the student still has borrowed books).

## Features

**For students**
- Register an account and log in
- Browse books with search (title or author), a genre filter and page-by-page results
- Borrow books for 7 days, return them, and request a 7-day extension
- Borrowing limit based on a **trust score**: 2 books, plus 1 more for every 10 trust points
- Top 3 most active borrowers get a bonus on their limit; the 3 most popular books need a trust score of 10
- Loan history, editable profile and a leaderboard of top books and students

**For admins**
- Add, edit and delete books
- Manage student members
- Loan registry with search and month/year filters
- Approve or reject extension requests
- Reports: total books, members, active and overdue loans, a monthly loans graph, top 5 books and students, and print/export to PDF

## Built with
- Java (JDK 21), Swing for the interface
- MySQL with JDBC (MySQL Connector/J)
- MVC structure: `model`, `view`, `controller` and `core` packages, with a singleton `Session` for the logged-in user

## How to run
1. Install **XAMPP** and start **MySQL**.
2. Open phpMyAdmin and **Import** `library_db_xampp.sql` to create the `library_db` database with sample data.
3. Download **MySQL Connector/J** and add the `.jar` to the project's build path in Eclipse.
4. Run `com.library.main.Main`.

Sample logins: `admin` / `1234` (admin), `siti.aishah` / `pass123` (student). These are demo accounts for a local test database only.
