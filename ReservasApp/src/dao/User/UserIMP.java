package dao.User;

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
    public User insert(User user) {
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
            return user; // 201
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // 400 o 500
        }
    }

    @Override
    public User update(User user) {
        String sql = "UPDATE user SET name = ?, dni = ?, email = ? WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getDni());
            stmt.setString(3, user.getEmail());
            stmt.setInt(4, user.getUser_id());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                return user; // 200 OK
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM user WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            return rows > 0; // 200 OK, 404 Not Found
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User findById(int id) {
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
                return null; // 404 Not Found
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<User> findAll() {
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
            return users; // 200 OK
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }


    @Override
    public User findByDni(String dni) {
        String sql = "SELECT * FROM user WHERE dni = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, dni);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getString("name"),
                            rs.getString("dni"),
                            rs.getString("email")
                    );
                }
                return null; // 404 Not Found
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public User findByEmail(String email) {
        String sql = "SELECT * FROM user WHERE email = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getString("name"),
                            rs.getString("dni"),
                            rs.getString("email")
                    );
                }
                return null; // 404 Not Found
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
