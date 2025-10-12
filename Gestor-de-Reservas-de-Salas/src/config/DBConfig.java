package config;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;
public class DBConfig {
    private Connection connection;
    public Connection getConnection() throws SQLException{
        if (connection == null || connection.isClosed()) {
            
        
        try {
            InputStream inputStream = DBConfig.class.getClassLoader().getResourceAsStream("db.properties");

            if (inputStream == null) {
                throw new RuntimeException("db.properties file not found");
            }
            Properties properties = new Properties();
            properties.load(inputStream);
            String url = properties.getProperty("DB_URL");
            String user = properties.getProperty("DB_USER");
            String password = properties.getProperty("DB_PASSWORD");
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Connection succesfuly");

        } catch (Exception e) {
            throw new SQLException("Connection with database failed "+e.getMessage(), e);
        }
    }
    return connection;
    }    
}




   
