package view;

import util.ViewMessages;
import view.Room.RoomMenu;
import view.User.UserMenu;
import view.User.UserView;

public class MainMenu {
    private UserMenu userMenu;
    private RoomMenu roomMenu;

    public MainMenu(UserMenu userMenu, RoomMenu roomMenu){
        this.userMenu = userMenu;
        this.roomMenu = roomMenu;
    }

    public void menu(){
        String[] options = {"User", "Room", "Exit"};


        boolean flag = true;

        while (flag){
            String option = ViewMessages.showInputOptions("Choose an option", "Main Menu", options);
            switch (option){
                case "User":
                    userMenu.userMenu();
                    break;
                case "Room":
                    roomMenu.roomMenu();
                    break;
                case "Exit":
                    flag = false;
                    break;
            }
        }


    }
}
