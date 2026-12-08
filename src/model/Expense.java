package model;

public class Expense {
    private int expense_id;
    private String title;
    private double amount;
    private int category_id;
    private String expense_date;
    private String description;
    public Expense(int expense_id, String title, double amount, int category_id, String expense_date, String description) {
        this.expense_id = expense_id;
        this.title = title;
        this.amount = amount;
        this.category_id = category_id;
        this.expense_date = expense_date;
        this.description = description;
    }
    public int getExpenseId() {
        return expense_id;
    }
    public String getTitle() {
        return title;
    }
    public double getAmount() {
        return amount;
    }
    public int getCategoryId() {
        return category_id;
    }
    public String getExpenseDate() {
        return expense_date;
    }
    public String getDescription() {
        return description;
    }
    public void setExpenseId(int expense_id) {
        this.expense_id = expense_id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public void setCategoryId(int category_id) {
        this.category_id = category_id;
    }
    public void setExpenseDate(String expense_date) {
        this.expense_date = expense_date;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
