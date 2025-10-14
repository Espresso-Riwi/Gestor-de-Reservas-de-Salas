package util;

import dao.Room.RoomIMP;
import dao.User.UserIMP;
import error.DataAccessException;
import model.Room;
import model.User;

import java.sql.Connection;
import java.time.LocalTime;

public class Validations {

    private static Connection connection;

    public Validations(Connection connection){
        Validations.connection = connection;
    }

    private static String REGEX_INTEGER = "^-?\\d+$";
    private static String REGEX_DOUBLE = "^-?\\d+(\\.\\d+)?$";
    private static String REGEX_VALIDNAME = "^[A-Za-zÁÉÍÓÚáéíóúÑñÜü ]+$";
    private static String REGEX_POSITIVENUMBERS = "^\\d+(\\.\\d+)?$";
    private static String REGEX_STRINGSWITHLENGTH = "^[A-Za-zÁÉÍÓÚáéíóúÑñÜü ]{1,50}$";
    private static String REGEX_VALIDEMAIL = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    private static String REGEX_VALIDATETEXT = "^[a-zA-Z\\s\\-_\\.]+$";

    public static boolean isInteger(String number){
        return number.matches(REGEX_INTEGER);
    }

    public static boolean isDouble(String number){
        return number.matches(REGEX_DOUBLE);
    }

    public static boolean isPositive(String number){
        return number.matches(REGEX_POSITIVENUMBERS);
    }

    public static boolean isValidName(String string){
        return string.matches(REGEX_VALIDNAME.trim());
    }

    public static boolean isNameWithLength(String string){
        return string.matches(REGEX_STRINGSWITHLENGTH);
    }

    public static boolean isPositiveWithNumber(int number){
        return number > 0;
    }

    public static boolean isValidEmail(String string){
        return string.matches(REGEX_VALIDEMAIL.trim());
    }

    public static boolean isValidText(String string){ return string.matches(REGEX_VALIDATETEXT.trim());}

    public static boolean isValidTicketStatus(String status) {
        if (status == null) {
            return false;
        }
        return status.equalsIgnoreCase("open") ||
                status.equalsIgnoreCase("in_progress") ||
                status.equalsIgnoreCase("closed");
    }

    public static boolean userExist(String dni){
        try {
            UserIMP userIMP = new UserIMP(connection);
            User user = userIMP.findByDni(dni);
            return user != null;
        } catch (DataAccessException e) {
            // Log error and return false to indicate user doesn't exist (safe default)
            System.err.println("Error checking if user exists: " + e.getMessage());
            return false;
        }
    }

    public static boolean emailExist(String email){
        try {
            UserIMP userIMP = new UserIMP(connection);
            User user = userIMP.findByEmail(email);
            return user != null;
        } catch (DataAccessException e) {
            // Log error and return false to indicate email doesn't exist (safe default)
            System.err.println("Error checking if email exists: " + e.getMessage());
            return false;
        }
    }

    public static boolean roomExist(String room){
        try {
            RoomIMP roomIMP = new RoomIMP(connection);
            Room room1 = roomIMP.findRoomByName(room);
            return room1 != null;
        } catch (DataAccessException e) {
            // Log error and return false to indicate room doesn't exist (safe default)
            System.err.println("Error checking if room exists: " + e.getMessage());
            return false;
        }
    }

    public static boolean validateTime(LocalTime start_Time, LocalTime end_Time){
        return start_Time.isBefore(end_Time);
    }
}
