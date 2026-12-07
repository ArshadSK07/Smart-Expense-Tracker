package dao;
import java.sql.*;
import model.Category;
public class CategoryDAO {
    public void addCategory(Connection con, Category category){
        String sql="insert into categories (category_name) values(?)";
        try (PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,category.getCategoryName());
            ps.executeUpdate();
            System.out.println("Category added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void getAllCategories(Connection con){
        try (PreparedStatement stmt=con.prepareStatement("select * from categories")){
            ResultSet rs=stmt.executeQuery();
            while(rs.next()){
                
                System.out.print("Category ID: "+rs.getInt(1));
                System.out.println("  Category Name: "+rs.getString(2));
                System.out.println("-----------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getCategoryById(Connection con, Category category){
        String sql ="select * from categories where category_id = ?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1,category.getCategoryId());
            ResultSet rs = ps.executeQuery();
            System.out.println("category id="+rs.getInt(1));
            System.out.println("category name ="+rs.getString(2));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCategory(Connection con , Category cat){
        String sql = "update  category set category_name=? where category_id=?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, cat.getCategoryName() );
            ps.setInt(2, cat.getCategoryId());
            int rows=ps.executeUpdate();
            if(rows>1) System.out.println("update sucessfull!....");
            else System.out.println("update unsucessful");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void deleteCategory(Connection con , int id){
        String sql="delete category where category_id=?;";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            int rows=ps.executeUpdate();
            if(rows>1) System.out.println("deletion sucessfull!....");
            else System.out.println("deletion unsucessful");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void categoryExists(Connection con , String name){
        String sql= "select 1 from category where lower(category_name)=lower(?);";
        try(PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) System.out.println("it exists....");
            else System.out.println("not exists....");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
