package dao.Room;

import dao.DAO;
import error.DataAccessException;
import model.Room;

public interface RoomRepository extends DAO<Room> {
    Room findRoomByName(String room) throws DataAccessException;
}
