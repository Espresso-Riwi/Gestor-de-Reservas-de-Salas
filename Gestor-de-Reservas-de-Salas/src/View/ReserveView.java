package View;

import java.lang.ModuleLayer.Controller;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import Controller.ReserveController;
import Model.ReserveModel;
import utils.ReserveValidator;

import javax.swing.JOptionPane;

public class ReserveView {
        ReserveController reservecontroller = new ReserveController();

        public void createReserve() {
                int id_reserve = ReserveValidator.requestValidId("Ingrese el ID de la reserva:");
                int id_room = ReserveValidator.requestValidId("Ingrese el ID de la sala:");
                LocalDate date = ReserveValidator.requestValidDate("Ingrese la fecha de la reserva (yyyy-MM-dd):");
                LocalTime startTime = ReserveValidator.requestValidTime("Ingrese la hora de inicio (HH:mm):");
                LocalTime endTime = ReserveValidator.requestValidEndTime("Ingrese la hora de fin (HH:mm):", startTime);
                String organizer = ReserveValidator.requestValidOrganizer("Ingrese el nombre del organizador:");
                reservecontroller.createReserve(new ReserveModel(
                                id_reserve,
                                id_room,
                                date,
                                startTime,
                                endTime,
                                organizer));
        }

        public void searchReserve() {
                int id_reserve = ReserveValidator.requestValidId("Ingrese el ID de la reserva:");
                ReserveModel reserveModel = reservecontroller.searchReserve(id_reserve);
                if (reserveModel != null) {
                        JOptionPane.showMessageDialog(null, reserveModel.toString(), "Reserve", -1);
                }
        }

        public void listReserve() {
                try {
                        String idRoomStr = JOptionPane
                                        .showInputDialog("Ingrese el ID de la sala (o deje vacío para todas):");
                        String startStr = JOptionPane.showInputDialog("Ingrese hora de inicio (HH:mm) o deje vacío:");
                        String endStr = JOptionPane.showInputDialog("Ingrese hora de fin (HH:mm) o deje vacío:");

                        Integer idRoom = idRoomStr.isEmpty() ? null : Integer.parseInt(idRoomStr);
                        LocalTime startTime = startStr.isEmpty() ? null : LocalTime.parse(startStr);
                        LocalTime endTime = endStr.isEmpty() ? null : LocalTime.parse(endStr);

                        List<ReserveModel> reserves = reservecontroller.listReserve(idRoom, startTime, endTime);

                        String message = "";
                        for (ReserveModel r : reserves) {
                                message += r.toString() + "\n";
                        }

                        JOptionPane.showMessageDialog(null, message.isEmpty() ? "No hay reservas" : message);
                } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "Error al filtrar reservas: " + e.getMessage());
                }
        }

        public void cancelReserve() {
                int id_reserve = ReserveValidator.requestValidId("Ingrese el ID de la reserva:");
                reservecontroller.cancelReserve(id_reserve);
        }
}
