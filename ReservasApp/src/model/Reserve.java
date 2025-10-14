package model;

import java.sql.Time;
import java.sql.Date;

public class Reserve {
    protected int id_Reserve;
    protected int id_Room;
    protected String room;
    protected Date date;
    protected Time start_Time;
    protected Time end_Time;
    protected int user_id;
    protected String dni;


    public Reserve(int id_Reserve, int id_Room, Date date, Time start_Time, Time end_Time, int user_id) {
        setId_Reserve(id_Reserve);
        setId_Room(id_Room);
        setDate(date);
        setStart_Time(start_Time);
        setEnd_Time(end_Time);
        setUser_id(user_id);
    }

    public Reserve(int id_Reserve, String room, Date date, Time start_Time,  Time end_Time, String dni) {
        setId_Reserve(id_Reserve);
        setRoom(room);
        setDate(date);
        setEnd_Time(end_Time);
        setStart_Time(start_Time);
        setDni(dni);
    }

    public Reserve(String room, Date date, Time start_Time,  Time end_Time, String dni) {
        setRoom(room);
        setDate(date);
        setEnd_Time(end_Time);
        setStart_Time(start_Time);
        setDni(dni);
    }




    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public int getId_Reserve() {
        return id_Reserve;
    }

    public void setId_Reserve(int id_Reserve) {
        this.id_Reserve = id_Reserve;
    }

    public int getId_Room() {
        return id_Room;
    }

    public void setId_Room(int id_Room) {
        this.id_Room = id_Room;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Time getStart_Time() {
        return start_Time;
    }

    public void setStart_Time(Time start_Time) {
        this.start_Time = start_Time;
    }

    public Time getEnd_Time() {
        return end_Time;
    }

    public void setEnd_Time(Time end_Time) {
        this.end_Time = end_Time;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    @Override
    public String toString() {
        return "Reserve ID: " + id_Reserve +
               "\nRoom: " + (room != null ? room : id_Room) +
               "\nDate: " + date +
               "\nStart Time: " + start_Time +
               "\nEnd Time: " + end_Time +
               "\nUser DNI: " + (dni != null ? dni : "ID: " + user_id) +
               "\n\n";
    }
}
