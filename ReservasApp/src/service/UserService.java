package service;

import dao.User.UserRepository;
import model.User;

import java.util.HashMap;
import java.util.List;

public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers(){
        return userRepository.getAllUsers();
    }

    public User getUserById(int id){
        return userRepository.getUserById(id);
    }

    public HashMap<String, String> createUser(User user){
        HashMap<String, String> response = new HashMap<>();
        if (userRepository.getUserById(user.getUser_id()) != null){
            response.put("message", "There is a user created with that dni");
//          response.put("StatusCode", "409");
            return response;
        }

        if (userRepository.createUser(user) == null){
            response.put("message", "There is a problem creating the user");
//            response.put("StatusCode", "400");
        }else {
            response.put("message", "User created successfully");
//            response.put("StatusCode", "200");
        }
        return response;
    }

}
