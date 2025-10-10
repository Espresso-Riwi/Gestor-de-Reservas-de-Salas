package dao.Room;

import dao.DAO;
import model.Room;

import java.util.List;

public interface RoomRepository extends DAO<Room> {
    Room findRoomByName(String room);
}
