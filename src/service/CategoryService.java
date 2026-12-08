
package service;

import config.DBConnection;
import dao.CategoryDAO;
import model.Category;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryService {

    private CategoryDAO categoryDAO = new CategoryDAO();

    // Add Category
    public boolean addCategory(Category category) {
        if (category == null ||
            category.getCategoryName() == null ||
            category.getCategoryName().trim().isEmpty()) {

            System.out.println("Invalid category name!");
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {

            String name = category.getCategoryName().trim();

            if (categoryDAO.categoryExists(con, name)) {
                System.out.println("Category already exists!");
                return false;
            }

            return categoryDAO.addCategory(con, category);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Get All Categories
    public List<Category> getAllCategories() {
        try (Connection con = DBConnection.getConnection()) {
            return categoryDAO.getAllCategories(con);

        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    // Get Category By ID
    public Category getCategoryById(int categoryId) {
        if (categoryId <= 0) {
            return null;
        }

        try (Connection con = DBConnection.getConnection()) {
            return categoryDAO.getCategoryById(con, categoryId);

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Update Category
    public boolean updateCategory(Category category) {
        if (category == null ||
            category.getCategoryId() <= 0 ||
            category.getCategoryName() == null ||
            category.getCategoryName().trim().isEmpty()) {

            System.out.println("Invalid category details!");
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (categoryDAO.getCategoryById(con, category.getCategoryId()) == null) {
                System.out.println("Category not found!");
                return false;
            }

            return categoryDAO.updateCategory(con, category);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Delete Category
    public boolean deleteCategory(int categoryId) {
        if (categoryId <= 0) {
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {

            if (categoryDAO.getCategoryById(con, categoryId) == null) {
                System.out.println("Category not found!");
                return false;
            }

            return categoryDAO.deleteCategory(con, categoryId);

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Check Category Exists
    public boolean categoryExists(String categoryName) {
        if (categoryName == null || categoryName.trim().isEmpty()) {
            return false;
        }

        try (Connection con = DBConnection.getConnection()) {
            return categoryDAO.categoryExists(con, categoryName.trim());

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
