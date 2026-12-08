
package service;

import config.DBConnection;
import dao.ExpenseDAO;
import dao.CategoryDAO;
import model.Expense;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ExpenseService {

    private ExpenseDAO expenseDAO = new ExpenseDAO();
    private CategoryDAO categoryDAO = new CategoryDAO();

    // Validate expense details
    private boolean validateExpense(Expense expense) {
        if (expense == null) {
            return false;
        }

        if (expense.getTitle() == null || expense.getTitle().trim().isEmpty()) {
            return false;
        }

        if (expense.getAmount() <= 0) {
            return false;
        }

        if (expense.getCategoryId() <= 0) {
            return false;
        }

        try {
            LocalDate.parse(expense.getExpenseDate());
        } catch (Exception e) {
            return false;
        }

        return true;
    }

    // Add Expense
    public boolean addExpense(Expense expense) {
        if (!validateExpense(expense)) {
            System.out.println("Invalid expense details!");
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (categoryDAO.getCategoryById(con, expense.getCategoryId()) == null) {
                System.out.println("Category does not exist!");
                return false;
            }

            return expenseDAO.addExpense(con, expense);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get All Expenses
    public List<Expense> getAllExpenses() {
        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.getAllExpenses(con);

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Get Expense By ID
    public Expense getExpenseById(int expenseId) {
        if (expenseId <= 0) {
            return null;
        }

        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.getExpenseById(con, expenseId);

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Update Expense
    public boolean updateExpense(Expense expense) {
        if (!validateExpense(expense) || expense.getExpenseId() <= 0) {
            System.out.println("Invalid expense details!");
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (categoryDAO.getCategoryById(con, expense.getCategoryId()) == null) {
                System.out.println("Category does not exist!");
                return false;
            }

            if (expenseDAO.getExpenseById(con, expense.getExpenseId()) == null) {
                System.out.println("Expense not found!");
                return false;
            }

            return expenseDAO.updateExpense(con, expense);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete Expense
    public boolean deleteExpense(int expenseId) {
        if (expenseId <= 0) {
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.deleteExpense(con, expenseId);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get Expenses By Category
    public List<Expense> getExpensesByCategory(int categoryId) {
        if (categoryId <= 0) {
            return new ArrayList<>();
        }

        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.getExpensesByCategory(con, categoryId);

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Get Expenses By Date
    public List<Expense> getExpensesByDate(String date) {
        if (!isValidDate(date)) {
            return new ArrayList<>();
        }

        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.getExpensesByDate(con, date);

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Get Expenses Between Dates
    public List<Expense> getExpensesBetweenDates(String startDate, String endDate) {
        if (!isValidDate(startDate) || !isValidDate(endDate)) {
            return new ArrayList<>();
        }

        if (LocalDate.parse(startDate).isAfter(LocalDate.parse(endDate))) {
            System.out.println("Start date cannot be after end date!");
            return new ArrayList<>();
        }

        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.getExpensesBetweenDates(con, startDate, endDate);

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Search Expenses By Title
    public List<Expense> searchExpensesByTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            return new ArrayList<>();
        }

        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.searchExpensesByTitle(con, title.trim());

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Get Expenses By Month
    public List<Expense> getExpensesByMonth(int month, int year) {
        if (month < 1 || month > 12 || year < 1) {
            return new ArrayList<>();
        }

        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.getExpensesByMonth(con, month, year);

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Validate date format and actual date
    private boolean isValidDate(String date) {
        try {
            LocalDate.parse(date);
            return true;
        } catch (Exception e) {
            return false;
        }
        }
        public List<Expense> filterByCategory(int categoryId) {

        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.getExpensesByCategory(con, categoryId);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return new ArrayList<>();
    }
    public List<Expense> filterByDateRange(String startDate, String endDate) {

        try {
            LocalDate start = LocalDate.parse(startDate);
            LocalDate end = LocalDate.parse(endDate);

            if (start.isAfter(end)) {
                System.out.println("Start date cannot be after end date.");
                return new ArrayList<>();
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Use YYYY-MM-DD.");
            return new ArrayList<>();
        }

        try (Connection con = DBConnection.getConnection()) {
            return expenseDAO.getExpensesBetweenDates(con, startDate, endDate);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return new ArrayList<>();
    }
}
