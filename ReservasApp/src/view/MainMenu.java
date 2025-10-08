package view;

import util.ViewMessages;
import view.User.UserMenu;
import view.User.UserView;

public class MainMenu {
    private UserMenu userMenu;

    public MainMenu(UserMenu userMenu){
        this.userMenu = userMenu;
    }

    public void menu(){
        String[] options = {"User"};
        String option = ViewMessages.showInputOptions("Choose an option", "Main Menu", options);

        switch (option){
            case "User":
                userMenu.userMenu();
                break;
        }
    }
}
