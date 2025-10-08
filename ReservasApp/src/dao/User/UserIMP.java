package dao.User;

import model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserIMP implements UserRepository{

    private Connection connection;

    public UserIMP(Connection connection){
        this.connection = connection;
    }

    @Override
    public User createUser(User user) {
        String sql = "INSERT INTO user(name, dni, email) VALUES(?, ?, ?);";
        
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1, user.getName());
            ps.setString(2, user.getDni());
            ps.setString(3, user.getEmail());
            
            ps.executeUpdate();
            return user;
        }catch (SQLException e){
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<User> getAllUsers() {
        String sql = "SELECT * FROM user;";
        List<User> userList = new ArrayList<>();

        try(PreparedStatement ps = connection.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();){


            while (rs.next()){
                userList.add(new User(
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("dni"),
                        rs.getString("email")
                    ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }

        return userList;
    }

    @Override
    public User getUserById(int id) {
        String sql = "SELECT * FROM user where user_id = ?";
        
        try(PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();){

            if (rs.next()){
                return new User(
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("dni"),
                        rs.getString("email")
                );
            }
        }catch (SQLException e){
            e.printStackTrace();
            return null;

        }
        return null;
    }
}
