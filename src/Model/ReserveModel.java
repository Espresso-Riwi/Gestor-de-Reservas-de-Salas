package Model;

public class ReserveModel{
    private int id_reserve;
    private String date;
    private String startTime;
    private String endTime;
    private String organize;
    
    public ReserveModel(int id_reserve, String date, String startTime, String endTime, String organize) {
        this.id_reserve = id_reserve;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.organize = organize;
    }

    public int getId_reserve() {
        return id_reserve;
    }

    public void setId_reserve(int id_reserve) {
        this.id_reserve = id_reserve;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getOrganize() {
        return organize;
    }

    public void setOrganize(String organize) {
        this.organize = organize;
    }

    
}
