## Database Configuration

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