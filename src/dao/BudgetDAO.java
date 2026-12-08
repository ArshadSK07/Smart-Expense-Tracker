
package dao;

import config.DBConnection;
import model.Budget;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class BudgetDAO {

    // Set Budget
    public boolean setBudget(Connection con, Budget budget) {
        String sql = "INSERT INTO budgets (category_id, monthly_limit, budget_month) VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, budget.getCategoryId());
            ps.setDouble(2, budget.getMonthlyLimit());
            ps.setDate(3, Date.valueOf(budget.getBudgetMonth()));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Budget By Category And Month
    public Budget getBudgetByCategoryAndMonth(Connection con, int categoryId, String month) {
        String sql = "SELECT * FROM budgets WHERE category_id = ? AND budget_month = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ps.setDate(2, Date.valueOf(month));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Budget(
                        rs.getInt("budget_id"),
                        rs.getInt("category_id"),
                        rs.getDouble("monthly_limit"),
                        rs.getString("budget_month")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get All Budgets
    public List<Budget> getAllBudgets(Connection con) {
        List<Budget> budgets = new ArrayList<>();

        String sql = "SELECT * FROM budgets ORDER BY budget_month DESC";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Budget budget = new Budget(
                    rs.getInt("budget_id"),
                    rs.getInt("category_id"),
                    rs.getDouble("monthly_limit"),
                    rs.getString("budget_month")
                );

                budgets.add(budget);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return budgets;
    }

    // Update Budget
    public boolean updateBudget(Connection con, Budget budget) {
        String sql = "UPDATE budgets SET monthly_limit = ? WHERE budget_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, budget.getMonthlyLimit());
            ps.setInt(2, budget.getBudgetId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Budget
    public boolean deleteBudget(Connection con, int budgetId) {
        String sql = "DELETE FROM budgets WHERE budget_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, budgetId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Get Monthly Spending By Category
    public double getMonthlySpending(Connection con, int categoryId, String month) {
        String sql = """
                SELECT COALESCE(SUM(amount), 0)
                FROM expenses
                WHERE category_id = ?
                AND expense_date >= ?
                AND expense_date < DATE_ADD(?, INTERVAL 1 MONTH)
                """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ps.setDate(2, Date.valueOf(month));
            ps.setDate(3, Date.valueOf(month));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0.0;
    }
    public Budget getBudgetById(Connection con, int budgetId) {

        String sql = "SELECT * FROM budgets WHERE budget_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, budgetId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Budget(
                        rs.getInt("budget_id"),
                        rs.getInt("category_id"),
                        rs.getDouble("monthly_limit"),
                        rs.getString("budget_month")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
