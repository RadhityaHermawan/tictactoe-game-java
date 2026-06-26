# Simple Tic-Tac-Toe Game with Java Swing, Login, and Statistics

## Student Information
| Field       | Detail                                      |
|-------------|---------------------------------------------|
| Name        | [Nama Mahasiswa]                            |
| Student ID  | [NRP Mahasiswa]                             |
| Class       | ES234211 – Programming Fundamental          |

---

## Project Description

This is a simple **Tic-Tac-Toe** game built using **Java Swing GUI**. The player
competes against the computer: the player uses **X** and the computer uses **O**.

The application includes:
- Login system connected to a MySQL/PostgreSQL/SQL Server database
- Tic-Tac-Toe game with an intelligent computer opponent
- Statistics recording (wins, losses, draws, score)
- Top 5 Scorers leaderboard retrieved from the database

---

## Features

- **Login** using username and password stored in the database
- **Tic-Tac-Toe** game with Swing-based 3×3 board (9 JButtons)
- Computer AI (blocks player, tries to win, falls back to random)
- **Win / Lose / Draw** detection
- **Statistics** recording per player (wins, losses, draws, score)
- **My Statistics** window showing personal results
- **Top 5 Scorers** window using JTable, data from database

### Score Calculation
| Result | Score Change |
|--------|-------------|
| Win    | +10 points  |
| Draw   | +3 points   |
| Lose   | +0 points   |

---

## Database

- **DBMS used**: MySQL (can be changed to PostgreSQL or SQL Server)
- **Database name**: `game_project`
- **Table name**: `players` (one table only)

### Table Schema
```sql
CREATE TABLE players (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    wins     INT DEFAULT 0,
    losses   INT DEFAULT 0,
    draws    INT DEFAULT 0,
    score    INT DEFAULT 0
);
```

---

## How to Run

### Prerequisites
- Java JDK 8 or higher
- MySQL Server (or PostgreSQL / SQL Server)
- MySQL Connector/J JAR (JDBC driver)

### Step 1 — Create the database
```bash
mysql -u root -p
```
Then run:
```sql
SOURCE database/schema.sql;
```
Or open `database/schema.sql` in MySQL Workbench and execute it.

### Step 2 — Configure the database connection
Open `src/DatabaseManager.java` and change these values:
```java
private static final String URL      = "jdbc:mysql://localhost:3306/game_project?useSSL=false&serverTimezone=UTC";
private static final String USER     = "root";
private static final String PASSWORD = "";   // your MySQL password
```

### Step 3 — Add the JDBC driver
Download **mysql-connector-java-x.x.x.jar** from https://dev.mysql.com/downloads/connector/j/
and add it to the project classpath.

**In IntelliJ IDEA:**
- File → Project Structure → Libraries → + → select the JAR

**In Eclipse:**
- Right-click project → Build Path → Add External Archives → select the JAR

### Step 4 — Run the program
Run `Main.java`. The Login Window will appear.

**Default accounts:**
| Username  | Password |
|-----------|----------|
| student1  | 12345    |
| student2  | 12345    |
| student3  | 12345    |
| student4  | 12345    |
| student5  | 12345    |

---

## Class Explanation

| Class              | Responsibility                                                    |
|--------------------|-------------------------------------------------------------------|
| `Main`             | Entry point. Opens LoginFrame using SwingUtilities.invokeLater(). |
| `DatabaseManager`  | Provides JDBC connection to the database.                         |
| `Player`           | Model class storing player data (id, username, wins, losses, draws, score). |
| `PlayerService`    | Service class: login(), updateStatistics(), getTopFiveScorers(), getPlayerById(). |
| `GameBoard`        | Stores the 3×3 board state as a char array.                       |
| `GameLogic`        | Handles move validation, winner checking, draw checking, and computer AI. |
| `LoginFrame`       | Swing login window with username/password fields.                 |
| `MainMenuFrame`    | Swing main menu with Start Game, Statistics, Top 5, Logout, Exit. |
| `GameFrame`        | Swing game window with 9 JButtons for the board.                  |
| `StatisticsFrame`  | Shows personal stats fetched fresh from the database.             |
| `TopScorersFrame`  | Shows Top 5 players in a JTable, data from database.              |

---

## Program Flow

```
Main.java
  └─► LoginFrame
        └─► PlayerService.login()  ──► Database
              ├─ Login FAIL → Show JOptionPane error
              └─ Login OK  → MainMenuFrame
                    ├─ Start Game     → GameFrame
                    │     └─ Game ends → PlayerService.updateStatistics() → Database
                    ├─ My Statistics  → StatisticsFrame (reads from DB)
                    ├─ Top 5 Scorers → TopScorersFrame (reads from DB)
                    ├─ Logout        → LoginFrame
                    └─ Exit          → System.exit(0)
```

---

## Repository Structure

```
student-swing-game-project/
├── src/
│   ├── Main.java
│   ├── DatabaseManager.java
│   ├── Player.java
│   ├── PlayerService.java
│   ├── GameBoard.java
│   ├── GameLogic.java
│   ├── LoginFrame.java
│   ├── MainMenuFrame.java
│   ├── GameFrame.java
│   ├── StatisticsFrame.java
│   └── TopScorersFrame.java
├── database/
│   └── schema.sql
├── screenshots/
│   ├── login-window.png
│   ├── main-menu.png
│   ├── game-window.png
│   ├── statistics-window.png
│   └── top-scorers-window.png
└── README.md
```

---

## Screenshots

> *(Add screenshots of the running application here)*

| Login Window | Game Window |
|---|---|
| ![login](screenshots/login-window.png) | ![game](screenshots/game-window.png) |

| Statistics Window | Top 5 Scorers |
|---|---|
| ![stats](screenshots/statistics-window.png) | ![top5](screenshots/top-scorers-window.png) |

---

## GitHub Repository
[Link GitHub Repository]

## YouTube Video
[Link Video YouTube]
