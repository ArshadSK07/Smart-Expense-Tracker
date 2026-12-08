## Database Configuration
# Smart Expense Tracker

A console-based **Smart Expense Tracker** developed using **Core Java, JDBC, and MySQL**. This application helps users manage their daily expenses, organize spending by categories, set monthly budgets, and monitor their spending through a menu-driven interface.

## Features

### Expense Management
- Add new expenses
- View all expenses
- Search expenses by ID or title
- Update existing expenses
- Delete expenses
- Filter expenses by category
- Search expenses by date
- View expenses between two dates
- View monthly expenses

### Category Management
- Add new expense categories
- View all categories
- Search categories by ID
- Update category names
- Delete categories
- Prevent duplicate category names

### Budget Management
- Set monthly budgets for categories
- View all budgets
- Search budgets by category and month
- Update monthly budget limits
- Delete budgets
- Calculate monthly spending
- Check remaining budget
- Monitor budget status

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application development |
| JDBC | Database connectivity |
| MySQL | Data storage and management |
| VS Code | Development environment |
| Git & GitHub | Version control |

## Project Architecture

The application follows a layered architecture to separate responsibilities.

```text
              Main.java
                  |
                  v
             Service Layer
                  |
                  v
               DAO Layer
                  |
                  v
              DBConnection
                  |
                  v
             MySQL Database
```

- **Main:** Handles menu-driven user interaction and input.
- **Model:** Represents application entities such as Expense, Category, and Budget.
- **Service:** Handles business logic and input validation.
- **DAO:** Performs database operations using JDBC.
- **Config:** Manages the MySQL database connection.
- **Util:** Contains reusable helper and validation methods.

## Project Structure

```text
SmartExpenseTracker/
│
├── src/
│   ├── Main.java
│   │
│   ├── config/
│   │   └── DBConnection.java
│   │
│   ├── model/
│   │   ├── Expense.java
│   │   ├── Category.java
│   │   └── Budget.java
│   │
│   ├── dao/
│   │   ├── ExpenseDAO.java
│   │   ├── CategoryDAO.java
│   │   └── BudgetDAO.java
│   │
│   ├── service/
│   │   ├── ExpenseService.java
│   │   ├── CategoryService.java
│   │   └── BudgetService.java
│   │
│   └── util/
│
├── database/
│   └── schema.sql
│
├── lib/
│   └── mysql-connector-j.jar
│
├── bin/
│
└── README.md
```

## Database Setup

### 1. Create the database

Open MySQL Workbench or your MySQL command line and execute the SQL script located in:

`database/schema.sql`

The database contains three main tables:

- `categories` – Stores expense categories.
- `expenses` – Stores individual expense records.
- `budgets` – Stores monthly category-wise budget limits.

### 2. Configure database connectivity

Update the database URL, username, and password in `src/config/DBConnection.java`.

Use your own local MySQL credentials. Do not upload real database passwords to GitHub.

## How to Run

### Prerequisites

- JDK 17 or later
- MySQL Server
- MySQL Connector/J
- VS Code or another Java IDE

### Step 1: Clone the repository

```bash
git clone https://github.com/YOUR-USERNAME/SmartExpenseTracker.git
```

### Step 2: Open the project

```bash
cd SmartExpenseTracker
```

### Step 3: Configure MySQL

- Create the database using `database/schema.sql`.
- Update your database credentials in `DBConnection.java`.
- Place the MySQL Connector/J JAR file inside the `lib` directory.

### Step 4: Compile the project

Run this command in PowerShell from the project root:

```powershell
javac -d bin (Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

### Step 5: Run the application

```powershell
$jar = (Get-ChildItem .\lib\mysql-connector-j-*.jar | Select-Object -First 1).FullName

java -cp "bin;$jar" Main
```

## Learning Outcomes

Through this project, I practiced:

- Java object-oriented programming
- JDBC database connectivity
- SQL queries and relational database design
- CRUD operations
- PreparedStatement and ResultSet
- Exception handling
- Layered application architecture
- Separation of business logic and database operations
- Input validation and data handling

## Future Enhancements

- Generate monthly expense reports.
- Add graphical charts for spending analysis.
- Implement user authentication.
- Export expense reports to PDF or CSV.
- Develop a graphical user interface.
- Add a web-based interface using Java backend technologies.

## Author

**Arshad**

B.Tech – Computer Science and Engineering

---

If you find this project useful, feel free to explore the repository!
This project uses environment variables to protect database credentials.

Configure the following environment variables before running the application:

- `SMART_EXPENSE_DB_URL`
- `SMART_EXPENSE_DB_USER`
- `SMART_EXPENSE_DB_PASSWORD`

Example for Windows PowerShell:

```powershell
$env:SMART_EXPENSE_DB_URL="jdbc:mysql://localhost:3306/smart_expense_tracker"
$env:SMART_EXPENSE_DB_USER="root"
$env:SMART_EXPENSE_DB_PASSWORD="your_password"
```

Replace the example credentials with your own local MySQL configuration.