package view.User;


import controller.UserController;
import dao.User.UserIMP;
import dao.User.UserRepository;
import service.UserService;
import util.Validations;
import util.ViewMessages;


import java.sql.Connection;
import java.util.Map;

public class UserView {

    private Connection connection;

    public UserView(Connection connection){
        this.connection = connection;
    }

    public UserController getUserController() {
        UserRepository repo = new UserIMP(connection);
        UserService service = new UserService(repo);
        return new UserController(service);
    }

    public void createUser(){
        String name = null;
        String dni = null;
        String email = null;

        do {
            name = ViewMessages.showInput("Enter your Name: ", "User name").trim();
        }while(!Validations.isValidName(name));

        do {
            dni = ViewMessages.showInput("Enter your DNI: ", "User DNI").trim();
        }while (!Validations.isPositive(dni));

        do {
            email = ViewMessages.showInput("Enter your Email: ", "User Email").trim();
        }while (!Validations.isValidEmail(email));

        Map<String, Object> response = getUserController().createUser(name, dni, email);
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "Response");
    }

    public void showAllUsers(){
        Map<String, Object> response = getUserController().getAllUsers();
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "All users");
    }
}
