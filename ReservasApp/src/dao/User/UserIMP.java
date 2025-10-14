package dao.User;

import error.DataAccessException;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserIMP implements UserRepository{

    private Connection connection;

    public UserIMP(Connection connection){
        this.connection = connection;
    }

    @Override
    public User insert(User user) throws DataAccessException {
        String sql = "INSERT INTO user (name, dni, email) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getDni());
            stmt.setString(3, user.getEmail());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    user.setUser_id(rs.getInt(1));
                }
            }
            return user;
        } catch (SQLException e) {
            throw new DataAccessException("Error inserting user: " + e.getMessage(), e);
        }
    }

    @Override
    public User update(User user) throws DataAccessException {
        String sql = "UPDATE user SET name = ?, dni = ?, email = ? WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getDni());
            stmt.setString(3, user.getEmail());
            stmt.setInt(4, user.getUser_id());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                return user;
            }
            return null;
        } catch (SQLException e) {
            throw new DataAccessException("Error updating user: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean delete(int id) throws DataAccessException {
        String sql = "DELETE FROM user WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            throw new DataAccessException("Error deleting user: " + e.getMessage(), e);
        }
    }

    @Override
    public User findById(int id) throws DataAccessException {
        String sql = "SELECT * FROM user WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("user_id"),
                            rs.getString("name"),
                            rs.getString("dni"),
                            rs.getString("email")
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding user by id: " + e.getMessage(), e);
        }
    }

    @Override
    public List<User> findAll() throws DataAccessException {
        String sql = "SELECT * FROM user";
        List<User> users = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                users.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("dni"),
                        rs.getString("email")
                ));
            }
            return users;
        } catch (SQLException e) {
            throw new DataAccessException("Error finding all users: " + e.getMessage(), e);
        }
    }

    @Override
    public User findByDni(String dni) throws DataAccessException {
        String sql = "SELECT * FROM user WHERE dni = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, dni);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("user_id"),
                            rs.getString("name"),
                            rs.getString("dni"),
                            rs.getString("email")
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding user by DNI: " + e.getMessage(), e);
        }
    }

    @Override
    public User findByEmail(String email) throws DataAccessException {
        String sql = "SELECT * FROM user WHERE email = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("user_id"),
                            rs.getString("name"),
                            rs.getString("dni"),
                            rs.getString("email")
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error finding user by email: " + e.getMessage(), e);
        }
    }
}
