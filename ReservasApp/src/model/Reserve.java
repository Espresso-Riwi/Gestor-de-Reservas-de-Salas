package model;

import java.util.Date;

public class Reserve {
    protected int id_Reserve;
    protected int id_Room;
    protected Date date;
    protected Date start_Time;
    protected Date end_Time;
    protected User user;

    public Reserve(int id_Reserve, int id_Room, Date date, Date start_Time, Date end_Time, User user) {
        setId_Reserve(id_Reserve);
        setId_Room(id_Room);
        setDate(date);
        setStart_Time(start_Time);
        setEnd_Time(end_Time);
        setUser(user);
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

    public Date getStart_Time() {
        return start_Time;
    }

    public void setStart_Time(Date start_Time) {
        this.start_Time = start_Time;
    }

    public Date getEnd_Time() {
        return end_Time;
    }

    public void setEnd_Time(Date end_Time) {
        this.end_Time = end_Time;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "";
    }
}

