package service;
import model.Category;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Expense;

public class ExpenseService {


    public void searchExpenseByTile(Connection con,Expense expense){
        String sql="select * from expenses where title like ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,expense.getTitle());
            ResultSet rs = ps.executeQuery(sql);
            while(rs.next()){
                 System.out.println("expense id="+rs.getInt(1));
                System.out.println("title ="+rs.getString(2));
                System.out.println("amount ="+rs.getDouble(3));
                System.out.println("Category id ="+rs.getInt(4));
                System.out.println("Expense date "+rs.getString(5));
                System.out.println("description ="+rs.getString(6));
                System.out.println("-----------------------------");
            }
        }
        catch(SQLException e){
                e.printStackTrace();
        }
    }

    public void filterByCategoryId(Connection con, Category cate){
        String sql="select * from expenses where category_id = ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,cate.getCategoryId());
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                System.out.println("expense id="+rs.getInt(1));
                System.out.println("title ="+rs.getString(2));
                System.out.println("amount ="+rs.getDouble(3));
                System.out.println("Category id ="+rs.getInt(4));
                System.out.println("Expense date "+rs.getString(5));
                System.out.println("description ="+rs.getString(6));
                System.out.println("-----------------------------");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void filterByDateRange(Connection con, String d1, String d2){
        String sql="select * from expenses where expense_date  between ? and ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,d1);
            ps.setString(2, d2);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                System.out.println("expense id="+rs.getInt(1));
                System.out.println("title ="+rs.getString(2));
                System.out.println("amount ="+rs.getDouble(3));
                System.out.println("Category id ="+rs.getInt(4));
                System.out.println("Expense date "+rs.getString(5));
                System.out.println("description ="+rs.getString(6));
                System.out.println("-----------------------------");
            }
        }catch(SQLException e ){
            e.printStackTrace();
        }
    }

}

