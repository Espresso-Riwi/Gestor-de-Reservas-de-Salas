package dao.Room;

import model.Room;

import java.util.List;

public interface RoomRepository {
    List<Room> getAllRooms();
    void createRoom();
}
