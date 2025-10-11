package app;

import config.DBConnection;
import controller.ReserveController;
import controller.RoomController;
import controller.UserController;
import dao.Reserve.ReserveIMP;
import dao.Reserve.ReserveRepository;
import dao.Room.RoomIMP;
import dao.Room.RoomRepository;
import dao.User.UserIMP;
import dao.User.UserRepository;
import service.ReserveService;
import service.RoomService;
import service.UserService;
import util.Validations;
import view.MainMenu;
import view.Reserve.ReserveMenu;
import view.Reserve.ReserveView;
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
        ReserveRepository reserveRepository = new ReserveIMP(dbConnection.getConnection());

        Validations validations = new Validations(dbConnection.getConnection());

        UserService userService = new UserService(userRepository);
        RoomService roomService = new RoomService(roomRepository);
        ReserveService reserveService = new ReserveService(reserveRepository);

        UserController userController = new UserController(userService);
        RoomController roomController = new RoomController(roomService);
        ReserveController reserveController = new ReserveController(reserveService);

        UserView userView = new UserView(userController);
        RoomView roomView = new RoomView(roomController);
        ReserveView reserveView = new ReserveView(reserveController);

        UserMenu userMenu = new UserMenu(userView);
        RoomMenu roomMenu = new RoomMenu(roomView);
        ReserveMenu reserveMenu = new ReserveMenu(reserveView);

        MainMenu mainMenu = new MainMenu(userMenu, roomMenu, reserveMenu);

        mainMenu.menu();
    }
}
