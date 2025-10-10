package view.Room;

import controller.RoomController;
import util.Validations;
import util.ViewMessages;

import java.util.Map;

public class RoomView {

    private RoomController roomController;

    public RoomView(RoomController roomController){
        this.roomController = roomController;
    }

    public void createRoom(){
        String room = null;
        String room_Description = null;

        do {
            room = ViewMessages.showInput("Enter room number: ", "Room").trim();
        }while(!Validations.isInteger(room) || !Validations.isPositive(room));

        do {
            room_Description = ViewMessages.showInput("Enter the room description", "Room").trim();
        }while (!Validations.isValidText(room_Description));

        Map<String, Object> response = roomController.createRooms(room, room_Description);
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "Response");
    }

    public void ShowAllRooms(){
        Map<String, Object> response = roomController.getAllRooms();
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "All rooms");
    }

    public void showRoomByName(){
        String room = null;
        do {
            room = ViewMessages.showInput("Enter room number: ", "Room").trim();
        }while(!Validations.isInteger(room) || !Validations.isPositive(room));

        Map<String, Object> response = roomController.getRoomByName(room);
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "Response");
    }
}
