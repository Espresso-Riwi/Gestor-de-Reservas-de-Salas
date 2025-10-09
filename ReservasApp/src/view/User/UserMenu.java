package view.User;


import controller.UserController;
import dao.User.UserIMP;
import dao.User.UserRepository;
import model.User;
import service.UserService;
import util.ViewMessages;

public class UserMenu {

    private UserView userView;

    public UserMenu(UserView userView){
       this.userView = userView;
    }

    public void userMenu(){
        String[] options = {"Create an user", "Show user reserves", "Show all users", "Show user by dni"};
        String option = ViewMessages.showInputOptions("Choose an option", "Users Menu", options);

        switch (option){
            case "Create an user":
                userView.createUser();
                break;
            case "Show user reserves":
                break;
            case "Show all users":
                userView.showAllUsers();
                break;
            case "Show user by dni":
                break;
        }
    }
}
