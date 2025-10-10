package view.User;


import controller.UserController;
import util.Validations;
import util.ViewMessages;

import java.util.Map;

public class UserView {

    private UserController userController;

    public UserView(UserController userController){
        this.userController = userController;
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

        Map<String, Object> response = userController.createUser(name, dni, email);
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "Response");
    }

    public void showAllUsers(){
        Map<String, Object> response = userController.getAllUsers();
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "All users");
    }

    public void showUserByDni(){
        String dni = null;

        do {
            dni = ViewMessages.showInput("Enter your DNI: ", "User DNI").trim();
        }while (!Validations.isPositive(dni));

        Map<String, Object> response = userController.getUserByDni(dni);
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "User");
    }

    public void showUserByEmail(){
        String email = null;

        do {
            email = ViewMessages.showInput("Enter your Email: ", "User Email").trim();
        }while (!Validations.isValidEmail(email));

        Map<String, Object> response = userController.getUserByEmail(email);
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "User");
    }
}
