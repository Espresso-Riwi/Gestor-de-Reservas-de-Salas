package view.Room;

import util.ViewMessages;

public class RoomMenu {

    private RoomView roomView;

    public RoomMenu(RoomView roomView){
        this.roomView = roomView;
    }

    public void roomMenu(){
        String[] options = {"Create a room", "Show all rooms", "Show room by name"};
        String option = ViewMessages.showInputOptions("Choose an option", "Room menu", options);

        switch (option){
            case "Create a room":
                roomView.createRoom();
                break;
            case "Show all rooms":
                roomView.ShowAllRooms();
                break;
            case "Show room by name":
                roomView.showRoomByName();
                break;
        }
    }
}
