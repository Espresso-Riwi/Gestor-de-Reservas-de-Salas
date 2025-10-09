package app;

import config.DBConnection;
import controller.UserController;
import dao.User.UserIMP;
import dao.User.UserRepository;
import model.User;
import service.UserService;
import view.MainMenu;
import view.User.UserMenu;
import view.User.UserView;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        DBConnection dbConnection = new DBConnection();

        UserRepository userRepository = new UserIMP(dbConnection.getConnection());

        UserService userService = new UserService(userRepository);

        UserController userController = new UserController(userService);

        UserView userView = new UserView(userController);

        UserMenu userMenu = new UserMenu(userView);

        MainMenu mainMenu = new MainMenu(userMenu);

        mainMenu.menu();
    }
}
