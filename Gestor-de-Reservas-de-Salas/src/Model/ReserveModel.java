package Model;

import java.time.LocalTime;
import java.time.LocalDate;

public class ReserveModel {
    private int id_reserve;
    private int id_room;
    private LocalDate date;
    private LocalTime start_time;
    private LocalTime end_time;
    private String organize;

    public ReserveModel(int id_reserve, int id_room, LocalDate date, LocalTime start_time, LocalTime end_time,
            String organize) {
        this.id_reserve = id_reserve;
        this.id_room = id_room;
        this.date = date;
        this.start_time = start_time;
        this.end_time = end_time;
        this.organize = organize;
    }

    public int getId_reserve() {
        return id_reserve;
    }

    public void setId_reserve(int id_reserve) {
        this.id_reserve = id_reserve;
    }

    public int getId_room() {
        return id_room;
    }

    public void setId_room(int id_room) {
        this.id_room = id_room;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStart_time() {
        return start_time;
    }

    public void setStart_time(LocalTime start_time) {
        this.start_time = start_time;
    }

    public LocalTime getEnd_time() {
        return end_time;
    }

    public void setEnd_time(LocalTime end_time) {
        this.end_time = end_time;
    }

    public String getOrganize() {
        return organize;
    }

    public void setOrganize(String organize) {
        this.organize = organize;
    }

    @Override
    public String toString() {
        return "Reserva #" + id_reserve +
                "\nSala: " + id_room +
                "\nFecha: " + date +
                "\nHora inicio: " + start_time +
                "\nHora fin: " + end_time +
                "\nOrganizador: " + organize +
                "\n-----------------------------";
    }

}
