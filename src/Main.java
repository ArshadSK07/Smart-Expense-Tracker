
import java.util.List;
import java.util.Scanner;

import model.Expense;
import model.Category;
import model.Budget;

import service.ExpenseService;
import service.CategoryService;
import service.BudgetService;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    private static ExpenseService expenseService = new ExpenseService();
    private static CategoryService categoryService = new CategoryService();
    private static BudgetService budgetService = new BudgetService();

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       SMART EXPENSE TRACKER");
        System.out.println("================================");

        boolean running = true;

        while (running) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Expense Management");
            System.out.println("2. Category Management");
            System.out.println("3. Budget Management");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    expenseMenu();
                    break;

                case 2:
                    categoryMenu();
                    break;

                case 3:
                    budgetMenu();
                    break;

                case 0:
                    running = false;
                    System.out.println("Thank you for using Smart Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

        sc.close();
    }

    // ================= EXPENSE MENU =================

    private static void expenseMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n======= EXPENSE MANAGEMENT =======");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Search Expense by ID");
            System.out.println("4. Update Expense");
            System.out.println("5. Delete Expense");
            System.out.println("6. View Expenses by Category");
            System.out.println("7. View Expenses by Date");
            System.out.println("8. View Expenses Between Dates");
            System.out.println("9. Search Expense by Title");
            System.out.println("10. View Expenses by Month");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    addExpense();
                    break;

                case 2:
                    viewAllExpenses();
                    break;

                case 3:
                    searchExpense();
                    break;

                case 4:
                    updateExpense();
                    break;

                case 5:
                    deleteExpense();
                    break;

                case 6:
                    viewExpensesByCategory();
                    break;

                case 7:
                    viewExpensesByDate();
                    break;

                case 8:
                    viewExpensesBetweenDates();
                    break;

                case 9:
                    searchExpensesByTitle();
                    break;

                case 10:
                    viewExpensesByMonth();
                    break;

                case 0:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addExpense() {

        System.out.print("Enter expense title: ");
        String title = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = readDouble();

        System.out.print("Enter category ID: ");
        int categoryId = readInt();

        System.out.print("Enter expense date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter description: ");
        String description = sc.nextLine();

        Expense expense = new Expense(
                0, title, amount, categoryId, date, description
        );

        if (expenseService.addExpense(expense)) {
            System.out.println("Expense added successfully!");
        } else {
            System.out.println("Unable to add expense.");
        }
    }

    private static void viewAllExpenses() {

        List<Expense> expenses = expenseService.getAllExpenses();

        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        for (Expense expense : expenses) {
            displayExpense(expense);
        }
    }

    private static void searchExpense() {

        System.out.print("Enter expense ID: ");
        int id = readInt();

        Expense expense = expenseService.getExpenseById(id);

        if (expense == null) {
            System.out.println("Expense not found.");
        } else {
            displayExpense(expense);
        }
    }

    private static void updateExpense() {

        System.out.print("Enter expense ID to update: ");
        int id = readInt();

        Expense existing = expenseService.getExpenseById(id);

        if (existing == null) {
            System.out.println("Expense not found.");
            return;
        }

        System.out.print("Enter new title: ");
        String title = sc.nextLine();

        System.out.print("Enter new amount: ");
        double amount = readDouble();

        System.out.print("Enter new category ID: ");
        int categoryId = readInt();

        System.out.print("Enter new date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter new description: ");
        String description = sc.nextLine();

        Expense expense = new Expense(
                id, title, amount, categoryId, date, description
        );

        if (expenseService.updateExpense(expense)) {
            System.out.println("Expense updated successfully!");
        } else {
            System.out.println("Unable to update expense.");
        }
    }

    private static void deleteExpense() {

        System.out.print("Enter expense ID to delete: ");
        int id = readInt();

        if (expenseService.deleteExpense(id)) {
            System.out.println("Expense deleted successfully!");
        } else {
            System.out.println("Unable to delete expense.");
        }
    }

    private static void viewExpensesByCategory() {

        System.out.print("Enter category ID: ");
        int categoryId = readInt();

        List<Expense> expenses =
                expenseService.filterByCategory(categoryId);

        displayExpenses(expenses);
    }

    private static void viewExpensesByDate() {

        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        List<Expense> expenses =
                expenseService.getExpensesByDate(date);

        displayExpenses(expenses);
    }

    private static void viewExpensesBetweenDates() {

        System.out.print("Enter start date (YYYY-MM-DD): ");
        String startDate = sc.nextLine();

        System.out.print("Enter end date (YYYY-MM-DD): ");
        String endDate = sc.nextLine();

        List<Expense> expenses =
                expenseService.filterByDateRange(startDate, endDate);

        displayExpenses(expenses);
    }

    private static void searchExpensesByTitle() {

        System.out.print("Enter title to search: ");
        String title = sc.nextLine();

        List<Expense> expenses =
                expenseService.searchExpensesByTitle(title);

        displayExpenses(expenses);
    }

    private static void viewExpensesByMonth() {

        System.out.print("Enter month (1-12): ");
        int month = readInt();

        System.out.print("Enter year: ");
        int year = readInt();

        List<Expense> expenses =
                expenseService.getExpensesByMonth(month, year);

        displayExpenses(expenses);
    }

    // ================= CATEGORY MENU =================

    private static void categoryMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n======= CATEGORY MANAGEMENT =======");
            System.out.println("1. Add Category");
            System.out.println("2. View All Categories");
            System.out.println("3. Search Category by ID");
            System.out.println("4. Update Category");
            System.out.println("5. Delete Category");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    addCategory();
                    break;

                case 2:
                    viewAllCategories();
                    break;

                case 3:
                    searchCategory();
                    break;

                case 4:
                    updateCategory();
                    break;

                case 5:
                    deleteCategory();
                    break;

                case 0:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addCategory() {

        System.out.print("Enter category name: ");
        String name = sc.nextLine();

        Category category = new Category(0, name);

        if (categoryService.addCategory(category)) {
            System.out.println("Category added successfully!");
        } else {
            System.out.println("Unable to add category.");
        }
    }

    private static void viewAllCategories() {

        List<Category> categories = categoryService.getAllCategories();

        if (categories.isEmpty()) {
            System.out.println("No categories found.");
            return;
        }

        for (Category category : categories) {
            System.out.println(
                    "ID: " + category.getCategoryId()
                    + " | Name: " + category.getCategoryName()
            );
        }
    }

    private static void searchCategory() {

        System.out.print("Enter category ID: ");
        int id = readInt();

        Category category = categoryService.getCategoryById(id);

        if (category == null) {
            System.out.println("Category not found.");
        } else {
            System.out.println(
                    "ID: " + category.getCategoryId()
                    + " | Name: " + category.getCategoryName()
            );
        }
    }

    private static void updateCategory() {

        System.out.print("Enter category ID: ");
        int id = readInt();

        System.out.print("Enter new category name: ");
        String name = sc.nextLine();

        Category category = new Category(id, name);

        if (categoryService.updateCategory(category)) {
            System.out.println("Category updated successfully!");
        } else {
            System.out.println("Unable to update category.");
        }
    }

    private static void deleteCategory() {

        System.out.print("Enter category ID to delete: ");
        int id = readInt();

        if (categoryService.deleteCategory(id)) {
            System.out.println("Category deleted successfully!");
        } else {
            System.out.println(
                    "Unable to delete category. It may be linked to expenses or budgets."
            );
        }
    }

    // ================= BUDGET MENU =================

    private static void budgetMenu() {

        boolean back = false;

        while (!back) {

            System.out.println("\n======= BUDGET MANAGEMENT =======");
            System.out.println("1. Set Budget");
            System.out.println("2. View All Budgets");
            System.out.println("3. Search Budget by Category and Month");
            System.out.println("4. Update Budget");
            System.out.println("5. Delete Budget");
            System.out.println("6. View Monthly Spending");
            System.out.println("7. View Remaining Budget");
            System.out.println("8. View Budget Status");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    setBudget();
                    break;

                case 2:
                    viewAllBudgets();
                    break;

                case 3:
                    searchBudget();
                    break;

                case 4:
                    updateBudget();
                    break;

                case 5:
                    deleteBudget();
                    break;

                case 6:
                    viewMonthlySpending();
                    break;

                case 7:
                    viewRemainingBudget();
                    break;

                case 8:
                    viewBudgetStatus();
                    break;

                case 0:
                    back = true;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void setBudget() {

        System.out.print("Enter category ID: ");
        int categoryId = readInt();

        System.out.print("Enter monthly limit: ");
        double limit = readDouble();

        System.out.print("Enter budget month (YYYY-MM-01): ");
        String month = sc.nextLine();

        Budget budget = new Budget(0, categoryId, limit, month);

        if (budgetService.setBudget(budget)) {
            System.out.println("Budget set successfully!");
        } else {
            System.out.println("Unable to set budget.");
        }
    }

    private static void viewAllBudgets() {

        List<Budget> budgets = budgetService.getAllBudgets();

        if (budgets.isEmpty()) {
            System.out.println("No budgets found.");
            return;
        }

        for (Budget budget : budgets) {
            displayBudget(budget);
        }
    }

    private static void searchBudget() {

        System.out.print("Enter category ID: ");
        int categoryId = readInt();

        System.out.print("Enter budget month (YYYY-MM-01): ");
        String month = sc.nextLine();

        Budget budget =
                budgetService.getBudgetByCategoryAndMonth(categoryId, month);

        if (budget == null) {
            System.out.println("Budget not found.");
        } else {
            displayBudget(budget);
        }
    }

    private static void updateBudget() {

        System.out.print("Enter budget ID: ");
        int id = readInt();

        System.out.print("Enter new monthly limit: ");
        double limit = readDouble();

        // Fetch the existing budget so its category and month are preserved.
        Budget existing = budgetService.getBudgetById(id);

        if (existing == null) {
            System.out.println("Budget not found.");
            return;
        }

        Budget budget = new Budget(
                id,
                existing.getCategoryId(),
                limit,
                existing.getBudgetMonth()
        );

        if (budgetService.updateBudget(budget)) {
            System.out.println("Budget updated successfully!");
        } else {
            System.out.println("Unable to update budget.");
        }
    }

    private static void deleteBudget() {

        System.out.print("Enter budget ID: ");
        int id = readInt();

        if (budgetService.deleteBudget(id)) {
            System.out.println("Budget deleted successfully!");
        } else {
            System.out.println("Unable to delete budget.");
        }
    }

    private static void viewMonthlySpending() {

        System.out.print("Enter category ID: ");
        int categoryId = readInt();

        System.out.print("Enter month (YYYY-MM-01): ");
        String month = sc.nextLine();

        double spending =
                budgetService.getMonthlySpending(categoryId, month);

        System.out.println("Monthly spending: " + spending);
    }

    private static void viewRemainingBudget() {

        System.out.print("Enter category ID: ");
        int categoryId = readInt();

        System.out.print("Enter month (YYYY-MM-01): ");
        String month = sc.nextLine();

        double remaining =
                budgetService.getRemainingBudget(categoryId, month);

        System.out.println("Remaining budget: " + remaining);
    }

    private static void viewBudgetStatus() {

        System.out.print("Enter category ID: ");
        int categoryId = readInt();

        System.out.print("Enter month (YYYY-MM-01): ");
        String month = sc.nextLine();

        String status =
                budgetService.getBudgetStatus(categoryId, month);

        System.out.println("Budget status: " + status);
    }

    // ================= DISPLAY METHODS =================

    private static void displayExpense(Expense expense) {

        System.out.println("\n------------------------------");
        System.out.println("Expense ID: " + expense.getExpenseId());
        System.out.println("Title: " + expense.getTitle());
        System.out.println("Amount: " + expense.getAmount());
        System.out.println("Category ID: " + expense.getCategoryId());
        System.out.println("Date: " + expense.getExpenseDate());
        System.out.println("Description: " + expense.getDescription());
        System.out.println("------------------------------");
    }

    private static void displayExpenses(List<Expense> expenses) {

        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        for (Expense expense : expenses) {
            displayExpense(expense);
        }
    }

    private static void displayBudget(Budget budget) {

        System.out.println("\n------------------------------");
        System.out.println("Budget ID: " + budget.getBudgetId());
        System.out.println("Category ID: " + budget.getCategoryId());
        System.out.println("Monthly Limit: " + budget.getMonthlyLimit());
        System.out.println("Budget Month: " + budget.getBudgetMonth());
        System.out.println("------------------------------");
    }

    // ================= INPUT METHODS =================

    private static int readInt() {

        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }

    private static double readDouble() {

        while (true) {
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid amount: ");
            }
        }
    }
}
