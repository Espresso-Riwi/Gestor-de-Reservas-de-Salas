package service;

import dao.Room.RoomRepository;
import error.DataAccessException;
import error.ServiceException;
import model.Room;

import java.util.List;

public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository){
        this.roomRepository = roomRepository;
    }

    public Room createRoom(Room room) {
        try {
            return roomRepository.insert(room);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to create room: " + e.getMessage(), e);
        }
    }

    public Room getRoomById(int id) {
        try {
            return roomRepository.findById(id);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to get room by id: " + e.getMessage(), e);
        }
    }

    public List<Room> getAllRooms() {
        try {
            return roomRepository.findAll();
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to get all rooms: " + e.getMessage(), e);
        }
    }

    public Room getRoomByName(String name){
        try {
            return roomRepository.findRoomByName(name);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to get room by name: " + e.getMessage(), e);
        }
    }
}
