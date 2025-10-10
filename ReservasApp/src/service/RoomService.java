package service;

import dao.Room.RoomRepository;
import model.Room;

import java.util.List;

public class RoomService {

    private RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository){
        this.roomRepository = roomRepository;
    }

    public Room createRoom(Room room) {
        return roomRepository.insert(room);
    }

    public Room getRoomById(int id) {
        return roomRepository.findById(id);
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room getRoomByName(String name){
        return roomRepository.findRoomByName(name);
    }
}
