package controller;

import model.User;
import service.UserService;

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
        }
        return response;

    }

    public HashMap<String, String> createUser(User user){
        HashMap<String, String> response = new HashMap<>();


        if (userRepository.createUser(user) == null){
            response.put("message", "There is a problem creating the user");
            response.put("StatusCode", "209");
        }else {
            response.put("message", "User created successfully");
            response.put("StatusCode", "200");
        }
        return response;
    }

}
