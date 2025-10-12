package utils;

import java.time.LocalDate;
import java.time.LocalTime;
import javax.swing.JOptionPane;

public class ReserveValidator {

    public static int requestValidId(String message) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, message);
            try {
                int id = Integer.parseInt(input);
                if (id > 0) return id;
                JOptionPane.showMessageDialog(null, "El ID debe ser mayor que 0");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un número entero válido");
            }
        }
    }

    public static LocalDate requestValidDate(String message) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, message);
            try {
                LocalDate date = LocalDate.parse(input);
                return date;
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese una fecha válida (yyyy-MM-dd)");
            }
        }
    }

    public static LocalTime requestValidTime(String message) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, message);
            try {
                return LocalTime.parse(input);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Ingrese una hora válida (HH:mm)");
            }
        }
    }

    public static String requestValidOrganizer(String message) {
        while (true) {
            String input = JOptionPane.showInputDialog(null, message);
            if (input != null && !input.trim().isEmpty()) return input.trim();
            JOptionPane.showMessageDialog(null, "El nombre del organizador no puede estar vacío");
        }
    }

    public static LocalTime requestValidEndTime(String message, LocalTime startTime) {
        while (true) {
            LocalTime endTime = requestValidTime(message);
            return endTime;
            
        }
    }
}
