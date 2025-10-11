package view;

import util.ViewMessages;
import view.Reserve.ReserveMenu;
import view.Room.RoomMenu;
import view.User.UserMenu;
import view.User.UserView;

public class MainMenu {
    private UserMenu userMenu;
    private RoomMenu roomMenu;
    private ReserveMenu reserveMenu;

    public MainMenu(UserMenu userMenu, RoomMenu roomMenu, ReserveMenu reserveMenu){
        this.userMenu = userMenu;
        this.roomMenu = roomMenu;
        this.reserveMenu = reserveMenu;
    }

    public void menu(){
        String[] options = {"User", "Room", "Reserve", "Exit"};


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
                case "Reserve":
                    reserveMenu.reserveMenu();
                    break;
                case "Exit":
                    flag = false;
                    break;
            }
        }


    }
}
