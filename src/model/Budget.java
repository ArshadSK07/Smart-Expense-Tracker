package model;

public class Budget {
    private int budget_id;
    private int category_id;
    private double monthly_limit;
    private String budget_month;
    public Budget(int budget_id, int category_id, double monthly_limit, String budget_month) {
        this.budget_id = budget_id;
        this.category_id = category_id;
        this.monthly_limit = monthly_limit;
        this.budget_month = budget_month;
    }
    public int getBudgetId() {
        return budget_id;
    } 
    public int getCategoryId() {
          return category_id;
     }
    public double getMonthlyLimit() {
        return monthly_limit;
    }
    public String getBudgetMonth() {
        return budget_month;
    }
    public void setBudgetId(int budget_id) {
        this.budget_id = budget_id;
    }
    public void setCategoryId(int category_id) {
        this.category_id = category_id;
    }
    public void setMonthlyLimit(double monthly_limit) {
        this.monthly_limit = monthly_limit;
    }
    public void setBudgetMonth(String budget_month) {
        this.budget_month = budget_month;
    }

}
