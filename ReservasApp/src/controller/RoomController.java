package controller;

import error.BadRequestException;
import error.ConflictException;
import error.ServiceException;
import http.HttpResponse;
import model.Room;
import service.RoomService;
import util.Validations;

import java.util.List;
import java.util.Map;

public class RoomController {

    private final RoomService roomService;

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
                throw new ConflictException("Room with this number already exists");
            }

            Room room1 = new Room(room, room_Description);

            Room created = roomService.createRoom(room1);
            if (created != null){
                return HttpResponse.buildResponse("Room was created successfully", 201);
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

    public Map<String, Object> getAllRooms() {
        try{
            List<Room> rooms = roomService.getAllRooms();

            if (rooms == null || rooms.isEmpty()){
                return HttpResponse.buildResponse("No rooms found", 204);
            }

            return HttpResponse.buildResponse(rooms, 200);
        } catch (Exception e) {
            return HttpResponse.buildResponse("Internal server error", 500);
        }
    }

    public Map<String, Object> getRoomByName(String name) {
        try{
            if (name == null || name.trim().isEmpty()) {
                throw new BadRequestException("Room number is required");
            }

            if (!Validations.isPositive(name) || !Validations.isInteger(name)) {
                throw new BadRequestException("Invalid room number format");
            }

            Room room = roomService.getRoomByName(name);

            if (room == null){
                return HttpResponse.buildResponse("No room found with that number", 404);
            }

            return HttpResponse.buildResponse(room, 200);
        } catch (BadRequestException e) {
            return HttpResponse.buildResponse(e.getMessage(), 400);
        } catch (Exception e) {
            return HttpResponse.buildResponse("Internal server error", 500);
        }
    }
}
