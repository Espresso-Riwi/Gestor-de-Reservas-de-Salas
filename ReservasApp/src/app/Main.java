package app;

import config.DBConnection;
import controller.RoomController;
import controller.UserController;
import dao.Room.RoomIMP;
import dao.Room.RoomRepository;
import dao.User.UserIMP;
import dao.User.UserRepository;
import service.RoomService;
import service.UserService;
import util.Validations;
import view.MainMenu;
import view.Room.RoomMenu;
import view.Room.RoomView;
import view.User.UserMenu;
import view.User.UserView;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        DBConnection dbConnection = new DBConnection();

        UserRepository userRepository = new UserIMP(dbConnection.getConnection());
        RoomRepository roomRepository = new RoomIMP(dbConnection.getConnection());

        Validations validations = new Validations(dbConnection.getConnection());

        UserService userService = new UserService(userRepository);
        RoomService roomService = new RoomService(roomRepository);

        UserController userController = new UserController(userService);
        RoomController roomController = new RoomController(roomService);

        UserView userView = new UserView(userController);
        RoomView roomView = new RoomView(roomController);

        UserMenu userMenu = new UserMenu(userView);
        RoomMenu roomMenu = new RoomMenu(roomView);

        MainMenu mainMenu = new MainMenu(userMenu, roomMenu);

        mainMenu.menu();
    }
}
