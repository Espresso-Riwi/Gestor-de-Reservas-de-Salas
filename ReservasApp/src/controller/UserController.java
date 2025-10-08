package controller;

import model.User;
import service.UserService;
import util.Validations;

import java.util.HashMap;
import java.util.List;

public class UserController {
    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    public HashMap<String, String> getAllUsers(){
        HashMap<String, String> response = new HashMap<>();
        List<User> userList = userService.getAllUsers();

        if (userList.isEmpty()){
            response.put("StatusCode", "204");
        }else{
            response.put("StatusCode", "200");
            response.put("Data", userList.toString());
        }
        return response;

    }

    public HashMap<String, String> createUser(User user){

        if (!Validations.isValidName(user.getName()) || !Validations.isInteger(user.getDni()) ||
                !Validations.isPositive(user.getDni()) || !Validations.isValidEmail(user.getEmail())){

            HashMap<String, String> response = new HashMap<>();
            response.put("StatusCode", "400");
            response.put("Message", "Invalid data");
            return response;
        }

        return userService.createUser(user);
    }

}
