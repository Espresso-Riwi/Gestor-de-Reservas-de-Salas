package controller;

import error.BadRequestException;
import error.ConflictException;
import error.ServiceException;
import http.HttpResponse;
import model.User;
import service.UserService;
import util.Validations;

import java.util.List;
import java.util.Map;


public class UserController {
    private UserService userService;


    public UserController(UserService userService){
        this.userService = userService;

    }

    public Map<String, Object> createUser(String name, String dni, String email) {
        try {
            if (name == null || dni == null || email == null ||
                    !Validations.isValidName(name) ||
                    !Validations.isInteger(dni) ||
                    !Validations.isValidEmail(email)) {
                throw new BadRequestException("Invalid or missing data");
            }

            if (Validations.userExist(dni)){
                throw new ConflictException("User with this DNI already exists");
            }

            if (Validations.emailExist(email)){
                throw new ConflictException("User with this email already exists");
            }

            User user = new User(name, dni, email);

            User created = userService.createUser(user);
            if (created != null){
                return HttpResponse.buildResponse("User was created successfully", 201);
            }else{
                throw new ServiceException("There is a problem with the server");
            }

        } catch (BadRequestException | ConflictException | ServiceException e) {
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        } catch (Exception e) {
            return HttpResponse.buildResponse("Internal server error", 500);
        }
    }

    public Map<String, Object> updateUser(String name, String dni, String email) {
        try {
            if (name == null || dni == null || email == null ||
                    !Validations.isValidName(name) ||
                    !Validations.isInteger(dni) ||
                    !Validations.isValidEmail(email)) {
                throw new BadRequestException("Invalid or missing data");
            }

            User user = new User(name, dni, email);

            User updated = userService.updateUser(user);
            return HttpResponse.buildResponse(updated, 200);

        } catch (Exception e) {
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        }
    }

    public Map<String, Object> getUserById(int id) {
        try {
            if (!Validations.isPositiveWithNumber(id)) {
                throw new BadRequestException("Invalid ID");
            }

            User user = userService.getUserById(id);
            return HttpResponse.buildResponse(user, 200);

        } catch (Exception e) {
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        }
    }

    public Map<String, Object> getAllUsers() {
        try {
            List<User> users = userService.getAllUsers();

            if (users == null || users.isEmpty()) {
                return HttpResponse.buildResponse("No users found", 204); // o 404
            }

            return HttpResponse.buildResponse(users, 200);
        } catch (Exception e) {
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        }
    }

    public Map<String, Object> deleteUser(int id) {
        try {
            if (!Validations.isPositiveWithNumber(id)) {
                throw new BadRequestException("Invalid ID");
            }

            userService.deleteUser(id);
            return HttpResponse.buildResponse("User deleted successfully", 200);

        } catch (Exception e) {
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        }
    }

    public Map<String, Object> getUserByDni(String dni) {
        try{
            if (!Validations.isPositive(dni) || !Validations.isInteger(dni)){
                throw new BadRequestException("Invalid DNI");
            }

            User user = userService.getUserByDni(dni);
            return HttpResponse.buildResponse(user, 200);

        }catch (Exception e){
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        }
    }

    public Map<String, Object> getUserByEmail(String email) {
        try{
            if (!Validations.isValidEmail(email) || email.trim().isEmpty()){
                throw new BadRequestException("Invalid Email");
            }

            User user = userService.getUserByEmail(email);
            return HttpResponse.buildResponse(user, 200);

        }catch (Exception e){
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        }
    }

}
