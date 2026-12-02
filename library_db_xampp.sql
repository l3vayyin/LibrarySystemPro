-- Library System Pro: database for XAMPP (fixed version of your team's library_db.sql)
-- Keeps your team's 50 books, 30 students and admin account, in the table layout the final code uses.
-- Import in phpMyAdmin: Import > choose this file > Import.
--
-- Logins:
--   Admin:    admin / 1234
--   Students: username = the part of their email before @, password = pass123
--             e.g.  siti.aishah / pass123   (trust score 15)
--                   ahmad.zul   / pass123   (trust score 8)
--                   tan.meiling / pass123   (trust score 2)
-- Loans below are sample data added so the reports and leaderboard have something to show.

DROP DATABASE IF EXISTS library_db;
CREATE DATABASE library_db CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE library_db;

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password VARCHAR(50) NOT NULL,
  role VARCHAR(20) NOT NULL DEFAULT 'student'
);

CREATE TABLE members (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  full_name VARCHAR(100) NOT NULL,
  phone VARCHAR(20),
  email VARCHAR(100),
  trust_score INT NOT NULL DEFAULT 0,
  max_book_limit INT DEFAULT 2,
  is_deleted TINYINT(1) DEFAULT 0,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE books (
  id INT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(150) NOT NULL,
  author VARCHAR(100),
  genre VARCHAR(50),
  isbn VARCHAR(20),
  status VARCHAR(20) NOT NULL DEFAULT 'Available',
  location VARCHAR(50) DEFAULT 'Main Stack',
  is_deleted TINYINT(1) DEFAULT 0
);

CREATE TABLE loans (
  id INT AUTO_INCREMENT PRIMARY KEY,
  member_id INT NOT NULL,
  book_id INT NOT NULL,
  issue_date DATE NOT NULL,
  due_date DATE NOT NULL,
  return_date DATE NULL,
  fine_amount DECIMAL(10,2) DEFAULT 0.00,
  status VARCHAR(30) NOT NULL DEFAULT 'Borrowed',
  FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE,
  FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE
);

INSERT INTO users (id, username, password, role) VALUES
(1, 'admin', '1234', 'admin'),
(2, 'siti.aishah', 'pass123', 'student'),
(3, 'hafiz.razak', 'pass123', 'student'),
(4, 'chong.wh', 'pass123', 'student'),
(5, 'thivya.m', 'pass123', 'student'),
(6, 'nurul.izzah', 'pass123', 'student'),
(7, 'ahmad.zul', 'pass123', 'student'),
(8, 'lee.jiaen', 'pass123', 'student'),
(9, 'rajesh.k', 'pass123', 'student'),
(10, 'farah.n', 'pass123', 'student'),
(11, 'kevin.tan', 'pass123', 'student'),
(12, 'nor.azlina', 'pass123', 'student'),
(13, 'sarah.lim', 'pass123', 'student'),
(14, 'muhammad.ali', 'pass123', 'student'),
(15, 'tan.meiling', 'pass123', 'student'),
(16, 'muthu.raju', 'pass123', 'student'),
(17, 'wan.huda', 'pass123', 'student'),
(18, 'jason.ng', 'pass123', 'student'),
(19, 'nur.fatin', 'pass123', 'student'),
(20, 'amirul.asyraf', 'pass123', 'student'),
(21, 'vivian.khoo', 'pass123', 'student'),
(22, 'ganesh.p', 'pass123', 'student'),
(23, 'zulaikha.r', 'pass123', 'student'),
(24, 'khairul.anuar', 'pass123', 'student'),
(25, 'lim.szemin', 'pass123', 'student'),
(26, 'siti.sarah', 'pass123', 'student'),
(27, 'brian.ooi', 'pass123', 'student'),
(28, 'nur.hidayah', 'pass123', 'student'),
(29, 'aiman.hakim', 'pass123', 'student'),
(30, 'jessica.w', 'pass123', 'student'),
(31, 'devi.ravi', 'pass123', 'student');

INSERT INTO members (id, user_id, full_name, phone, email, trust_score, max_book_limit, is_deleted) VALUES
(1, 2, 'Siti Aishah Binti Ahmad', '012-3456789', 'siti.aishah@student.utem.edu.my', 15, 10, 0),
(2, 3, 'Muhamad Hafiz Bin Razak', '019-8765432', 'hafiz.razak@student.utem.edu.my', 20, 10, 0),
(3, 4, 'Chong Wei Hong', '016-5551234', 'chong.wh@student.utem.edu.my', 12, 10, 0),
(4, 5, 'Thivya A/P Muthusamy', '014-9988776', 'thivya.m@student.utem.edu.my', 18, 10, 0),
(5, 6, 'Nurul Izzah Binti Osman', '013-2223344', 'nurul.izzah@student.utem.edu.my', 14, 10, 0),
(6, 7, 'Ahmad Zulfikar', '017-3344556', 'ahmad.zul@student.utem.edu.my', 8, 5, 0),
(7, 8, 'Lee Jia En', '011-12341234', 'lee.jiaen@student.utem.edu.my', 7, 5, 0),
(8, 9, 'Rajesh Kumar', '010-9876543', 'rajesh.k@student.utem.edu.my', 6, 5, 0),
(9, 10, 'Farah Nabilah', '018-7766554', 'farah.n@student.utem.edu.my', 9, 5, 0),
(10, 11, 'Kevin Tan', '012-4455667', 'kevin.tan@student.utem.edu.my', 6, 5, 0),
(11, 12, 'Nor Azlina Binti Yusuf', '013-3322111', 'nor.azlina@student.utem.edu.my', 8, 5, 0),
(12, 13, 'Sarah Lim', '016-6677889', 'sarah.lim@student.utem.edu.my', 7, 5, 0),
(13, 14, 'Muhammad Ali', '014-2233445', 'muhammad.ali@student.utem.edu.my', 0, 2, 0),
(14, 15, 'Tan Mei Ling', '017-9988001', 'tan.meiling@student.utem.edu.my', 2, 2, 0),
(15, 16, 'Muthu A/L Raju', '019-1122334', 'muthu.raju@student.utem.edu.my', 1, 2, 0),
(16, 17, 'Wan Nurul Huda', '012-5566778', 'wan.huda@student.utem.edu.my', 3, 2, 0),
(17, 18, 'Jason Ng', '011-22334455', 'jason.ng@student.utem.edu.my', 0, 2, 0),
(18, 19, 'Nur Fatin', '018-9900112', 'nur.fatin@student.utem.edu.my', 1, 2, 0),
(19, 20, 'Amirul Asyraf', '013-4455667', 'amirul.asyraf@student.utem.edu.my', 0, 2, 0),
(20, 21, 'Vivian Khoo', '016-7788990', 'vivian.khoo@student.utem.edu.my', 2, 2, 0),
(21, 22, 'Ganesh Pillai', '014-5566778', 'ganesh.p@student.utem.edu.my', 0, 2, 0),
(22, 23, 'Zulaikha Binti Rosli', '017-1122334', 'zulaikha.r@student.utem.edu.my', 1, 2, 0),
(23, 24, 'Khairul Anuar', '019-2233445', 'khairul.anuar@student.utem.edu.my', 0, 2, 0),
(24, 25, 'Lim Sze Min', '012-3344556', 'lim.szemin@student.utem.edu.my', 3, 2, 0),
(25, 26, 'Siti Sarah', '011-66778899', 'siti.sarah@student.utem.edu.my', 0, 2, 0),
(26, 27, 'Brian Ooi', '010-4455667', 'brian.ooi@student.utem.edu.my', 0, 2, 0),
(27, 28, 'Nur Hidayah', '018-2233445', 'nur.hidayah@student.utem.edu.my', 2, 2, 0),
(28, 29, 'Aiman Hakim', '013-5566778', 'aiman.hakim@student.utem.edu.my', 0, 2, 0),
(29, 30, 'Jessica Wong', '016-1122334', 'jessica.w@student.utem.edu.my', 1, 2, 0),
(30, 31, 'Devi A/P Ravi', '014-9988776', 'devi.ravi@student.utem.edu.my', 0, 2, 0);

INSERT INTO books (id, title, author, genre, isbn, status, location, is_deleted) VALUES
(1, 'To Kill a Mockingbird', 'Harper Lee', 'Fiction', '978-0061120084', 'Available', 'Shelf A', 0),
(2, '1984', 'George Orwell', 'Sci-Fi', '978-0451524935', 'Available', 'Shelf B', 0),
(3, 'The Great Gatsby', 'F. Scott Fitzgerald', 'Fiction', '978-0743273565', 'Available', 'Shelf A', 0),
(4, 'Pride and Prejudice', 'Jane Austen', 'Fiction', '978-1503290563', 'Available', 'Shelf A', 0),
(5, 'The Catcher in the Rye', 'J.D. Salinger', 'Fiction', '978-0316769488', 'Available', 'Shelf A', 0),
(6, 'The Alchemist', 'Paulo Coelho', 'Fiction', '978-0062315007', 'Available', 'Shelf A', 0),
(7, 'The Kite Runner', 'Khaled Hosseini', 'Fiction', '978-1594631931', 'Available', 'Shelf A', 0),
(8, 'Life of Pi', 'Yann Martel', 'Fiction', '978-0156027328', 'Available', 'Shelf A', 0),
(9, 'The Book Thief', 'Markus Zusak', 'Fiction', '978-0375842207', 'Available', 'Shelf A', 0),
(10, 'Animal Farm', 'George Orwell', 'Fiction', '978-0451526342', 'Available', 'Shelf A', 0),
(11, 'Harry Potter and the Sorcerers Stone', 'J.K. Rowling', 'Fantasy', '978-0590353427', 'Available', 'Shelf C', 0),
(12, 'The Hobbit', 'J.R.R. Tolkien', 'Fantasy', '978-0547928227', 'Available', 'Shelf C', 0),
(13, 'Dune', 'Frank Herbert', 'Sci-Fi', '978-0441172719', 'Available', 'Shelf B', 0),
(14, 'A Game of Thrones', 'George R.R. Martin', 'Fantasy', '978-0553103540', 'Available', 'Shelf C', 0),
(15, 'The Martian', 'Andy Weir', 'Sci-Fi', '978-0553418026', 'Available', 'Shelf B', 0),
(16, 'Ready Player One', 'Ernest Cline', 'Sci-Fi', '978-0307887436', 'Available', 'Shelf B', 0),
(17, 'Ender''s Game', 'Orson Scott Card', 'Sci-Fi', '978-0812550702', 'Available', 'Shelf B', 0),
(18, 'Brave New World', 'Aldous Huxley', 'Sci-Fi', '978-0060850524', 'Available', 'Shelf B', 0),
(19, 'The Chronicles of Narnia', 'C.S. Lewis', 'Fantasy', '978-0066238500', 'Available', 'Shelf C', 0),
(20, 'Percy Jackson: The Lightning Thief', 'Rick Riordan', 'Fantasy', '978-0786838653', 'Available', 'Shelf C', 0),
(21, 'The Da Vinci Code', 'Dan Brown', 'Fiction', '978-0307474278', 'Available', 'Shelf A', 0),
(22, 'Gone Girl', 'Gillian Flynn', 'Fiction', '978-0307588371', 'Available', 'Shelf A', 0),
(23, 'The Girl on the Train', 'Paula Hawkins', 'Fiction', '978-1594634024', 'Available', 'Shelf A', 0),
(24, 'The Silent Patient', 'Alex Michaelides', 'Fiction', '978-1250301697', 'Available', 'Shelf A', 0),
(25, 'Sherlock Holmes: The Complete Novels', 'Arthur Conan Doyle', 'Fiction', '978-0553328257', 'Available', 'Shelf A', 0),
(26, 'Angels & Demons', 'Dan Brown', 'Fiction', '978-0671027360', 'Available', 'Shelf A', 0),
(27, 'The Shining', 'Stephen King', 'Horror', '978-0307743657', 'Available', 'Shelf D', 0),
(28, 'It', 'Stephen King', 'Horror', '978-1501142970', 'Available', 'Shelf D', 0),
(29, 'The Godfather', 'Mario Puzo', 'Fiction', '978-0451205766', 'Available', 'Shelf A', 0),
(30, 'Big Little Lies', 'Liane Moriarty', 'Fiction', '978-0399167065', 'Available', 'Shelf A', 0),
(31, 'Atomic Habits', 'James Clear', 'Self-Help', '978-0735211292', 'Available', 'Shelf E', 0),
(32, 'Sapiens: A Brief History of Humankind', 'Yuval Noah Harari', 'History', '978-0062316097', 'Available', 'Shelf G', 0),
(33, 'Educated', 'Tara Westover', 'Biography', '978-0399590504', 'Available', 'Shelf G', 0),
(34, 'Becoming', 'Michelle Obama', 'Biography', '978-1524763138', 'Available', 'Shelf G', 0),
(35, 'The Power of Habit', 'Charles Duhigg', 'Self-Help', '978-0812981605', 'Available', 'Shelf E', 0),
(36, 'Thinking, Fast and Slow', 'Daniel Kahneman', 'Education', '978-0374275631', 'Available', 'Shelf F', 0),
(37, 'Rich Dad Poor Dad', 'Robert Kiyosaki', 'Self-Help', '978-1612680194', 'Available', 'Shelf E', 0),
(38, 'How to Win Friends and Influence People', 'Dale Carnegie', 'Self-Help', '978-0671027032', 'Available', 'Shelf E', 0),
(39, 'Quiet', 'Susan Cain', 'Self-Help', '978-0307352156', 'Available', 'Shelf E', 0),
(40, 'Outliers: The Story of Success', 'Malcolm Gladwell', 'Education', '978-0316017930', 'Available', 'Shelf F', 0),
(41, 'The Hunger Games', 'Suzanne Collins', 'Sci-Fi', '978-0439023481', 'Available', 'Shelf B', 0),
(42, 'Twilight', 'Stephenie Meyer', 'Fantasy', '978-0316015844', 'Available', 'Shelf C', 0),
(43, 'Divergent', 'Veronica Roth', 'Sci-Fi', '978-0062024039', 'Available', 'Shelf B', 0),
(44, 'The Fault in Our Stars', 'John Green', 'Fiction', '978-0525478812', 'Available', 'Shelf A', 0),
(45, 'The Maze Runner', 'James Dashner', 'Sci-Fi', '978-0385737951', 'Available', 'Shelf B', 0),
(46, 'The Giver', 'Lois Lowry', 'Sci-Fi', '978-0544336261', 'Available', 'Shelf B', 0),
(47, 'Miss Peregrines Home for Peculiar Children', 'Ransom Riggs', 'Fantasy', '978-1594744761', 'Available', 'Shelf C', 0),
(48, 'Wonder', 'R.J. Palacio', 'Fiction', '978-0375869020', 'Available', 'Shelf A', 0),
(49, 'The Perks of Being a Wallflower', 'Stephen Chbosky', 'Fiction', '978-0671027346', 'Available', 'Shelf A', 0),
(50, 'A Wrinkle in Time', 'Madeleine LEngle', 'Fantasy', '978-0312367541', 'Available', 'Shelf C', 0);

-- Sample loans: past returns, current loans (2 overdue) and 2 extension requests
INSERT INTO loans (member_id, book_id, issue_date, due_date, return_date, fine_amount, status) VALUES
(4, 11, DATE_SUB(CURDATE(), INTERVAL 52 DAY), DATE_SUB(CURDATE(), INTERVAL 45 DAY), DATE_SUB(CURDATE(), INTERVAL 46 DAY), 0.00, 'Returned'),
(6, 11, DATE_SUB(CURDATE(), INTERVAL 274 DAY), DATE_SUB(CURDATE(), INTERVAL 267 DAY), DATE_SUB(CURDATE(), INTERVAL 271 DAY), 0.00, 'Returned'),
(2, 12, DATE_SUB(CURDATE(), INTERVAL 50 DAY), DATE_SUB(CURDATE(), INTERVAL 43 DAY), DATE_SUB(CURDATE(), INTERVAL 47 DAY), 0.00, 'Returned'),
(3, 11, DATE_SUB(CURDATE(), INTERVAL 78 DAY), DATE_SUB(CURDATE(), INTERVAL 71 DAY), DATE_SUB(CURDATE(), INTERVAL 75 DAY), 0.00, 'Returned'),
(1, 12, DATE_SUB(CURDATE(), INTERVAL 40 DAY), DATE_SUB(CURDATE(), INTERVAL 33 DAY), DATE_SUB(CURDATE(), INTERVAL 37 DAY), 0.00, 'Returned'),
(2, 2, DATE_SUB(CURDATE(), INTERVAL 229 DAY), DATE_SUB(CURDATE(), INTERVAL 222 DAY), DATE_SUB(CURDATE(), INTERVAL 226 DAY), 0.00, 'Returned'),
(2, 2, DATE_SUB(CURDATE(), INTERVAL 107 DAY), DATE_SUB(CURDATE(), INTERVAL 100 DAY), DATE_SUB(CURDATE(), INTERVAL 105 DAY), 0.00, 'Returned'),
(3, 1, DATE_SUB(CURDATE(), INTERVAL 295 DAY), DATE_SUB(CURDATE(), INTERVAL 288 DAY), DATE_SUB(CURDATE(), INTERVAL 288 DAY), 0.00, 'Returned'),
(1, 13, DATE_SUB(CURDATE(), INTERVAL 269 DAY), DATE_SUB(CURDATE(), INTERVAL 262 DAY), DATE_SUB(CURDATE(), INTERVAL 262 DAY), 0.00, 'Returned'),
(9, 41, DATE_SUB(CURDATE(), INTERVAL 253 DAY), DATE_SUB(CURDATE(), INTERVAL 246 DAY), DATE_SUB(CURDATE(), INTERVAL 247 DAY), 0.00, 'Returned'),
(7, 2, DATE_SUB(CURDATE(), INTERVAL 142 DAY), DATE_SUB(CURDATE(), INTERVAL 135 DAY), DATE_SUB(CURDATE(), INTERVAL 139 DAY), 0.00, 'Returned'),
(3, 2, DATE_SUB(CURDATE(), INTERVAL 283 DAY), DATE_SUB(CURDATE(), INTERVAL 276 DAY), DATE_SUB(CURDATE(), INTERVAL 278 DAY), 0.00, 'Returned'),
(6, 22, DATE_SUB(CURDATE(), INTERVAL 162 DAY), DATE_SUB(CURDATE(), INTERVAL 155 DAY), DATE_SUB(CURDATE(), INTERVAL 156 DAY), 0.00, 'Returned'),
(2, 12, DATE_SUB(CURDATE(), INTERVAL 99 DAY), DATE_SUB(CURDATE(), INTERVAL 92 DAY), DATE_SUB(CURDATE(), INTERVAL 95 DAY), 0.00, 'Returned'),
(7, 11, DATE_SUB(CURDATE(), INTERVAL 54 DAY), DATE_SUB(CURDATE(), INTERVAL 47 DAY), DATE_SUB(CURDATE(), INTERVAL 48 DAY), 0.00, 'Returned'),
(6, 41, DATE_SUB(CURDATE(), INTERVAL 269 DAY), DATE_SUB(CURDATE(), INTERVAL 262 DAY), DATE_SUB(CURDATE(), INTERVAL 263 DAY), 0.00, 'Returned'),
(7, 1, DATE_SUB(CURDATE(), INTERVAL 153 DAY), DATE_SUB(CURDATE(), INTERVAL 146 DAY), DATE_SUB(CURDATE(), INTERVAL 148 DAY), 0.00, 'Returned'),
(2, 2, DATE_SUB(CURDATE(), INTERVAL 243 DAY), DATE_SUB(CURDATE(), INTERVAL 236 DAY), DATE_SUB(CURDATE(), INTERVAL 239 DAY), 0.00, 'Returned'),
(9, 41, DATE_SUB(CURDATE(), INTERVAL 26 DAY), DATE_SUB(CURDATE(), INTERVAL 19 DAY), DATE_SUB(CURDATE(), INTERVAL 21 DAY), 0.00, 'Returned'),
(4, 1, DATE_SUB(CURDATE(), INTERVAL 267 DAY), DATE_SUB(CURDATE(), INTERVAL 260 DAY), DATE_SUB(CURDATE(), INTERVAL 265 DAY), 0.00, 'Returned'),
(5, 13, DATE_SUB(CURDATE(), INTERVAL 218 DAY), DATE_SUB(CURDATE(), INTERVAL 211 DAY), DATE_SUB(CURDATE(), INTERVAL 213 DAY), 0.00, 'Returned'),
(7, 31, DATE_SUB(CURDATE(), INTERVAL 244 DAY), DATE_SUB(CURDATE(), INTERVAL 237 DAY), DATE_SUB(CURDATE(), INTERVAL 239 DAY), 0.00, 'Returned'),
(5, 12, DATE_SUB(CURDATE(), INTERVAL 296 DAY), DATE_SUB(CURDATE(), INTERVAL 289 DAY), DATE_SUB(CURDATE(), INTERVAL 292 DAY), 0.00, 'Returned'),
(9, 12, DATE_SUB(CURDATE(), INTERVAL 133 DAY), DATE_SUB(CURDATE(), INTERVAL 126 DAY), DATE_SUB(CURDATE(), INTERVAL 130 DAY), 0.00, 'Returned'),
(4, 13, DATE_SUB(CURDATE(), INTERVAL 134 DAY), DATE_SUB(CURDATE(), INTERVAL 127 DAY), DATE_SUB(CURDATE(), INTERVAL 132 DAY), 0.00, 'Returned'),
(4, 2, DATE_SUB(CURDATE(), INTERVAL 17 DAY), DATE_SUB(CURDATE(), INTERVAL 10 DAY), DATE_SUB(CURDATE(), INTERVAL 14 DAY), 0.00, 'Returned'),
(14, 41, DATE_SUB(CURDATE(), INTERVAL 79 DAY), DATE_SUB(CURDATE(), INTERVAL 72 DAY), DATE_SUB(CURDATE(), INTERVAL 72 DAY), 0.00, 'Returned'),
(28, 11, DATE_SUB(CURDATE(), INTERVAL 248 DAY), DATE_SUB(CURDATE(), INTERVAL 241 DAY), DATE_SUB(CURDATE(), INTERVAL 241 DAY), 0.00, 'Returned'),
(26, 12, DATE_SUB(CURDATE(), INTERVAL 219 DAY), DATE_SUB(CURDATE(), INTERVAL 212 DAY), DATE_SUB(CURDATE(), INTERVAL 214 DAY), 0.00, 'Returned'),
(7, 12, DATE_SUB(CURDATE(), INTERVAL 46 DAY), DATE_SUB(CURDATE(), INTERVAL 39 DAY), DATE_SUB(CURDATE(), INTERVAL 43 DAY), 0.00, 'Returned'),
(3, 31, DATE_SUB(CURDATE(), INTERVAL 71 DAY), DATE_SUB(CURDATE(), INTERVAL 64 DAY), DATE_SUB(CURDATE(), INTERVAL 67 DAY), 0.00, 'Returned'),
(1, 11, DATE_SUB(CURDATE(), INTERVAL 92 DAY), DATE_SUB(CURDATE(), INTERVAL 85 DAY), DATE_SUB(CURDATE(), INTERVAL 86 DAY), 0.00, 'Returned'),
(6, 11, DATE_SUB(CURDATE(), INTERVAL 51 DAY), DATE_SUB(CURDATE(), INTERVAL 44 DAY), DATE_SUB(CURDATE(), INTERVAL 48 DAY), 0.00, 'Returned'),
(9, 2, DATE_SUB(CURDATE(), INTERVAL 192 DAY), DATE_SUB(CURDATE(), INTERVAL 185 DAY), DATE_SUB(CURDATE(), INTERVAL 186 DAY), 0.00, 'Returned'),
(1, 15, DATE_SUB(CURDATE(), INTERVAL 3 DAY), DATE_ADD(DATE_SUB(CURDATE(), INTERVAL 3 DAY), INTERVAL 7 DAY), NULL, 0.00, 'Borrowed'),
(2, 24, DATE_SUB(CURDATE(), INTERVAL 4 DAY), DATE_ADD(DATE_SUB(CURDATE(), INTERVAL 4 DAY), INTERVAL 7 DAY), NULL, 0.00, 'Borrowed'),
(6, 27, DATE_SUB(CURDATE(), INTERVAL 12 DAY), DATE_ADD(DATE_SUB(CURDATE(), INTERVAL 12 DAY), INTERVAL 7 DAY), NULL, 0.00, 'Borrowed'),
(14, 20, DATE_SUB(CURDATE(), INTERVAL 10 DAY), DATE_ADD(DATE_SUB(CURDATE(), INTERVAL 10 DAY), INTERVAL 7 DAY), NULL, 0.00, 'Borrowed'),
(4, 33, DATE_SUB(CURDATE(), INTERVAL 5 DAY), DATE_ADD(DATE_SUB(CURDATE(), INTERVAL 5 DAY), INTERVAL 7 DAY), NULL, 0.00, 'Extension Requested'),
(7, 44, DATE_SUB(CURDATE(), INTERVAL 6 DAY), DATE_ADD(DATE_SUB(CURDATE(), INTERVAL 6 DAY), INTERVAL 7 DAY), NULL, 0.00, 'Extension Requested');

UPDATE books SET status = 'Borrowed' WHERE id IN (15, 24, 27, 20, 33, 44);
