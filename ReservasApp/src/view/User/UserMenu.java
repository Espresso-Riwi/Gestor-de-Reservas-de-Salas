package view.User;


import controller.UserController;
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
