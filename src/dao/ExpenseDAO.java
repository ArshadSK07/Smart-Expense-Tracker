package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Expense;

public class ExpenseDAO {
        public  void addExpense(Connection con, Expense expense){
        String sql="insert into expenses (title, amount, category_id, expense_date, description) values(?,?,?,?,?)";
        try (PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,expense.getTitle());
            ps.setDouble(2,expense.getAmount());    
            ps.setInt(3,expense.getCategoryId());
            ps.setString(4,expense.getExpenseDate());
            ps.setString(5,expense.getDescription());
            ps.executeUpdate();

            System.out.println("Expense added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAllExpenses(Connection con){
        try (PreparedStatement stmt=con.prepareStatement("select * from expenses")){
            ResultSet rs=stmt.executeQuery();
            while(rs.next()){
                int expense_id=rs.getInt("expense_id");
                String title=rs.getString("title");
                double amount=rs.getDouble("amount");
                int category_id=rs.getInt("category_id");
                String expense_date=rs.getString("expense_date");
                String description=rs.getString("description");

                System.out.println("Expense ID: "+expense_id);
                System.out.println("Title: "+title);
                System.out.println("Amount: "+amount);
                System.out.println("Category ID: "+category_id);
                System.out.println("Expense Date: "+expense_date);
                System.out.println("Description: "+description);
                System.out.println("-----------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void getExpenseById(Connection con,Expense expense){
        String sql ="select * from expenses where expense_id = ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,expense.getExpenseId());
            ResultSet rs = ps.executeQuery();
            System.out.println("expense id="+rs.getInt(1));
            System.out.println("title ="+rs.getString(2));
            System.out.println("amount ="+rs.getDouble(3));
            System.out.println("Category id ="+rs.getInt(4));
            System.out.println("Expense date "+rs.getString(5));
            System.out.println("description ="+rs.getString(6));
            System.out.println("-----------------------------");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void updateExpense(Connection con, Expense expense){
        String sql="update expenses set title=?, amount=?, category_id=?, expense_date=?, description=? where expense_id=?;";
        try (PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,expense.getTitle());
            ps.setDouble(2,expense.getAmount());    
            ps.setInt(3,expense.getCategoryId());
            ps.setString(4,expense.getExpenseDate());
            ps.setString(5,expense.getDescription());
            ps.setInt(6,expense.getExpenseId());
            int rowsUpdated=ps.executeUpdate();
            if(rowsUpdated>0){
                System.out.println("Expense updated successfully!");
            }else{
                System.out.println("Expense not found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteExpense(Connection con, Expense expense){
        String sql="delete expenses where id = ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, expense.getExpenseId());
            int rowsaffected=ps.executeUpdate(sql);
            if(rowsaffected == 1){
                System.out.println("deletion Successful!....");
            }else{
                System.out.println("deletion failed.....");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void getExpensesByCategory(Connection con, int categoryId){
        String sql = "select * from expenses where category_id = ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                System.out.println("Expense ID: "+rs.getInt(1));
                System.out.println("Title: "+rs.getString(2));
                System.out.println("Amount: "+rs.getDouble(3));
                System.out.println("Category ID: "+rs.getInt(4));
                System.out.println("Expense Date: "+rs.getString(5));
                System.out.println("Description: "+rs.getString(6));
                System.out.println("-----------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getExpensesByDate(Connection con, String date){
        String sql = "select * from expenses where expense_date = ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, date);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                System.out.println("Expense ID: "+rs.getInt(1));
                System.out.println("Title: "+rs.getString(2));
                System.out.println("Amount: "+rs.getDouble(3));
                System.out.println("Category ID: "+rs.getInt(4));
                System.out.println("Expense Date: "+rs.getString(5));
                System.out.println("Description: "+rs.getString(6));
                System.out.println("-----------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getExpensesBetweenDates(Connection con, String startDate, String endDate){
        String sql = "select * from expenses where expense_date between ? and ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, startDate);
            ps.setString(2, endDate);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                System.out.println("Expense ID: "+rs.getInt(1));
                System.out.println("Title: "+rs.getString(2));
                System.out.println("Amount: "+rs.getDouble(3));
                System.out.println("Category ID: "+rs.getInt(4));
                System.out.println("Expense Date: "+rs.getString(5));
                System.out.println("Description: "+rs.getString(6));
                System.out.println("-----------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void searchExpensesByTitle(Connection con, String title){
        String sql = "select * from expenses where title like ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, "%"+title+"%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                System.out.println("Expense ID: "+rs.getInt(1));
                System.out.println("Title: "+rs.getString(2));
                System.out.println("Amount: "+rs.getDouble(3));
                System.out.println("Category ID: "+rs.getInt(4));
                System.out.println("Expense Date: "+rs.getString(5));
                System.out.println("Description: "+rs.getString(6));
                System.out.println("-----------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getExpensesByMonth(Connection con, int month, int year){
        String sql = "select * from expenses where MONTH(expense_date) = ? and YEAR(expense_date) = ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, month);
            ps.setInt(2, year);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                System.out.println("Expense ID: "+rs.getInt(1));
                System.out.println("Title: "+rs.getString(2));
                System.out.println("Amount: "+rs.getDouble(3));
                System.out.println("Category ID: "+rs.getInt(4));
                System.out.println("Expense Date: "+rs.getString(5));
                System.out.println("Description: "+rs.getString(6));
                System.out.println("-----------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
