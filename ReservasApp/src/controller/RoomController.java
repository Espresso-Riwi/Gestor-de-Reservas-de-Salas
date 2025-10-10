package controller;

import error.BadRequestException;
import error.ServiceException;
import http.HttpResponse;
import model.Room;
import service.RoomService;
import util.Validations;

import java.util.List;
import java.util.Map;

public class RoomController {

    private RoomService roomService;

    public RoomController(RoomService roomService){
        this.roomService = roomService;
    }

    public Map<String, Object> createRooms(String room, String room_Description) {
        try{
            if (room == null || room_Description == null ||
                    !Validations.isPositive(room) ||
                    !Validations.isInteger(room) ||
                    room_Description.trim().isEmpty() ||
                    !Validations.isValidText(room_Description)
            ){
                throw new BadRequestException("Invalid or missing data");
            }

            if (Validations.roomExist(room)){
                return HttpResponse.buildResponse("Room with this number already exists", 409);
            }



            Room room1 = new Room(room, room_Description);

            Room created = roomService.createRoom(room1);
            if (created != null){
                return HttpResponse.buildResponse("Room was created successfully", 201);
            }else{
                throw new ServiceException("There is a problem with the server");
            }
        }catch (Exception e) {
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        }

    }

    public Map<String, Object> getAllRooms() {
        try{
            List<Room> rooms = roomService.getAllRooms();

            if (rooms == null || rooms.isEmpty()){
                return HttpResponse.buildResponse("No rooms found", 204);
            }

            return HttpResponse.buildResponse(rooms, 200);
        }catch (Exception e) {
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        }
    }

    public Map<String, Object> getRoomByName(String name) {
        try{
            Room room = roomService.getRoomByName(name);

            if (room == null){
                return HttpResponse.buildResponse("No room found with that number", 204);
            }

            return HttpResponse.buildResponse(room, 200);
        }catch (Exception e) {
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        }
    }
}
