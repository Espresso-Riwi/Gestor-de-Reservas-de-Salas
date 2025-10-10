package model;

public class Room {
    private int id_room;
    private String room;
    private String room_Description;

    public Room(int id_room, String room, String room_Description) {
        setId_room(id_room);
        setRoom(room);
        setRoom_Description(room_Description);
    }

    public Room(String room, String room_Description) {
        setRoom(room);
        setRoom_Description(room_Description);
    }

    public int getId_room() {
        return id_room;
    }

    public void setId_room(int id_room) {
        this.id_room = id_room;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getRoom_Description() {
        return room_Description;
    }

    public void setRoom_Description(String room_Description) {
        this.room_Description = room_Description;
    }

    @Override
    public String toString() {
        return "Room: "+room+"\nDescription: "+room_Description+"\n\n";
    }
}
