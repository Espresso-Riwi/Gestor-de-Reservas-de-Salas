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

    public String createUser(User user){
        if (userRepository.getUserById(user.getUser_id()) != null){
            return "There is a user created with that dni";
        }

        if (userRepository.createUser(user) == null){
            return "There is a problem creating the user";
        }else {
            return "User created successfully";
        }
    }

}
