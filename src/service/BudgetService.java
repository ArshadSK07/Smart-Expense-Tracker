
package service;

import config.DBConnection;
import dao.BudgetDAO;
import dao.CategoryDAO;
import model.Budget;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BudgetService {

    private BudgetDAO budgetDAO = new BudgetDAO();
    private CategoryDAO categoryDAO = new CategoryDAO();

    // Validate Budget
    private boolean validateBudget(Budget budget) {
        if (budget == null) {
            return false;
        }

        if (budget.getCategoryId() <= 0) {
            return false;
        }

        if (budget.getMonthlyLimit() <= 0) {
            return false;
        }

        return isValidMonth(budget.getBudgetMonth());
    }

    // Validate month format (YYYY-MM-01)
    private boolean isValidMonth(String month) {
        try {
            LocalDate date = LocalDate.parse(month);
            return date.getDayOfMonth() == 1;
        } catch (Exception e) {
            return false;
        }
    }

    // Set Budget
    public boolean setBudget(Budget budget) {
        if (!validateBudget(budget)) {
            System.out.println("Invalid budget details!");
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (categoryDAO.getCategoryById(con, budget.getCategoryId()) == null) {
                System.out.println("Category does not exist!");
                return false;
            }

            if (budgetDAO.getBudgetByCategoryAndMonth(
                    con, budget.getCategoryId(), budget.getBudgetMonth()) != null) {

                System.out.println("Budget already exists for this category and month!");
                return false;
            }

            return budgetDAO.setBudget(con, budget);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get All Budgets
    public List<Budget> getAllBudgets() {
        try (Connection con = DBConnection.getConnection()) {
            return budgetDAO.getAllBudgets(con);

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Get Budget By Category And Month
    public Budget getBudgetByCategoryAndMonth(int categoryId, String month) {
        if (categoryId <= 0 || !isValidMonth(month)) {
            return null;
        }

        try (Connection con = DBConnection.getConnection()) {
            return budgetDAO.getBudgetByCategoryAndMonth(con, categoryId, month);

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Update Budget
    public boolean updateBudget(Budget budget) {
        if (!validateBudget(budget) || budget.getBudgetId() <= 0) {
            System.out.println("Invalid budget details!");
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (categoryDAO.getCategoryById(con, budget.getCategoryId()) == null) {
                System.out.println("Category does not exist!");
                return false;
            }

            return budgetDAO.updateBudget(con,budget);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete Budget
    public boolean deleteBudget(int budgetId) {
        if (budgetId <= 0) {
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {
            return budgetDAO.deleteBudget(con ,budgetId);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get Monthly Spending
    public double getMonthlySpending(int categoryId, String month) {
        if (categoryId <= 0 || !isValidMonth(month)) {
            return 0.0;
        }

        try (Connection con = DBConnection.getConnection()) {
            return budgetDAO.getMonthlySpending(con,categoryId, month);

        } catch (SQLException e) {
            e.printStackTrace();
            return 0.0;
        }
    }

    // Calculate Remaining Budget
    public double getRemainingBudget(int categoryId, String month) {
        Budget budget = getBudgetByCategoryAndMonth(categoryId, month);

        if (budget == null) {
            return 0.0;
        }

        double spent = getMonthlySpending(categoryId, month);

        return budget.getMonthlyLimit() - spent;
    }

    // Get Budget Status
    public String getBudgetStatus(int categoryId, String month) {
        Budget budget = getBudgetByCategoryAndMonth(categoryId, month);

        if (budget == null) {
            return "No budget found!";
        }

        double spent = getMonthlySpending(categoryId, month);
        double limit = budget.getMonthlyLimit();

        if (spent > limit) {
            return "Budget exceeded!";
        } else if (spent >= limit * 0.80) {
            return "Near budget limit!";
        } else {
            return "Within budget!";
        }
    }
    public Budget getBudgetById(int budgetId) {

        if (budgetId <= 0) {
            return null;
        }

        try (Connection con = DBConnection.getConnection()) {

            return budgetDAO.getBudgetById(con, budgetId);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
