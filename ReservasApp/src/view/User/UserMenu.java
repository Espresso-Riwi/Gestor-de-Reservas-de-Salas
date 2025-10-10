package view.User;

import util.ViewMessages;

public class UserMenu {

    private UserView userView;

    public UserMenu(UserView userView){
       this.userView = userView;
    }

    public void userMenu(){
        String[] options = {"Create an user", "Show user reserves", "Show all users", "Show user by DNI", "Show user by Email"};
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
            case "Show user by DNI":
                userView.showUserByDni();
                break;
            case "Show user by Email":
                userView.showUserByEmail();
                break;
        }
    }
}
