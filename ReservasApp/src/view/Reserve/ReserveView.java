package view.Reserve;

import controller.ReserveController;
import util.Validations;
import util.ViewMessages;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Map;

public class ReserveView {
    private final ReserveController reserveController;

    public ReserveView(ReserveController reserveController) {
        this.reserveController = reserveController;
    }

    public void createReserve(){
        String room = null;
        LocalDate date = null;
        LocalTime start_Time = null;
        LocalTime end_Time = null;
        String dni = null;

        do {
            room = ViewMessages.showInput("Enter room number: ", "Room").trim();
        }while(!Validations.isInteger(room) || !Validations.isPositive(room));

        do {
            dni = ViewMessages.showInput("Enter your DNI: ", "User DNI").trim();
        }while (!Validations.isPositive(dni));

        do {
            String dateInput = ViewMessages.showInput("Enter date (YYYY-MM-DD): ", "Date").trim();
            try {
                date = LocalDate.parse(dateInput);
                if (date.isBefore(LocalDate.now())) {
                    ViewMessages.showWarningMessage("Date cannot be in the past", "Warning");
                    date = null;
                }
            } catch (Exception e) {
                ViewMessages.showWarningMessage("Invalid date format. Use YYYY-MM-DD", "Warning");
                date = null;
            }
        } while (date == null);

        do {
            String startTimeInput = ViewMessages.showInput("Enter start time (HH:MM): ", "Start Time").trim();
            try {
                start_Time = LocalTime.parse(startTimeInput);
            } catch (Exception e) {
                ViewMessages.showWarningMessage("Invalid time format. Use HH:MM", "Warning");
                start_Time = null;
            }
        } while (start_Time == null);

        do {
            String endTimeInput = ViewMessages.showInput("Enter end time (HH:MM): ", "End Time").trim();
            try {
                end_Time = LocalTime.parse(endTimeInput);
                if (!Validations.validateTime(start_Time, end_Time)){
                    ViewMessages.showWarningMessage("End time must be after start time", "Warning");
                    end_Time = null;
                }
            } catch (Exception e) {
                ViewMessages.showWarningMessage("Invalid time format. Use HH:MM", "Warning");
                end_Time = null;
            }
        } while (end_Time == null);

        Map<String, Object> response = reserveController.createReserve(room, date, start_Time, end_Time, dni);
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "Response");
    }

    public void showAllReserves(){
        Map<String, Object> response = reserveController.getAllReserves();
        String serverResponse = response.get("body").toString();
        ViewMessages.showInfoMessage(serverResponse, "All users");
    }



}
