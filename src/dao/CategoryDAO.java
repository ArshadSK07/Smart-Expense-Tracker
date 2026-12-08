
package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import model.Category;

public class CategoryDAO {

    // Add a new category
    public boolean addCategory(Connection con, Category category) {
        String sql = "INSERT INTO categories (category_name) VALUES (?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, category.getCategoryName());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Category added successfully!");
                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Display all categories
    
public List<Category> getAllCategories(Connection con) {
    List<Category> categories = new ArrayList<>();

    String sql = "SELECT * FROM categories";

    try (PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            Category category = new Category(
                rs.getInt("category_id"),
                rs.getString("category_name")
            );

            categories.add(category);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return categories;
}


    // Get category by ID
    public Category getCategoryById(Connection con, int id) {
        String sql = "SELECT * FROM categories WHERE category_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Category(
                        rs.getInt("category_id"),
                        rs.getString("category_name")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Update category
    public boolean updateCategory(Connection con, Category cat) {
        String sql = "UPDATE categories SET category_name = ? WHERE category_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cat.getCategoryName());
            ps.setInt(2, cat.getCategoryId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Category updated successfully!");
                return true;
            } else {
                System.out.println("Category not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete category
    public boolean deleteCategory(Connection con, int id) {
        String sql = "DELETE FROM categories WHERE category_id = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Category deleted successfully!");
                return true;
            } else {
                System.out.println("Category not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Check whether category exists
    public boolean categoryExists(Connection con, String name) {
        String sql = "SELECT 1 FROM categories WHERE LOWER(category_name) = LOWER(?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
