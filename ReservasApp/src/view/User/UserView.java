package view.User;

import controller.UserController;
import java.util.HashMap;

public class UserView {

    private UserController userController;

    public UserView(UserController userController){
        this.userController = userController;
    }

    public void showAllUsers(){
        HashMap<String, String> response = userController.getAllUsers();
        response.get("Data");
    }

}
