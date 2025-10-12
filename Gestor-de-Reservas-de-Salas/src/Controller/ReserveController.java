package Controller;

import java.time.LocalTime;
import java.util.List;

import javax.swing.JOptionPane;

import Model.ReserveModel;
import Service.ReserveService;
import errors.BadRequestException;
import errors.ConflictException;
import errors.DataAccesException;
import errors.NotFoundException;
import errors.ServiceException;

public class ReserveController {
    ReserveService reserveService = new ReserveService();

    public void createReserve(ReserveModel reserveModel) {

        try {
            reserveService.createReserve(reserveModel);
            JOptionPane.showMessageDialog(null, "✅ Solicitud procesada exitosamente (Código 200)");
        } catch (BadRequestException e) {
            JOptionPane.showMessageDialog(null, "datos inválidos o faltantes (code 400)");
        } catch (ConflictException e) {
            JOptionPane.showMessageDialog(null, "Chocque de horario, sala fuera de servicio o id duplicado(code 409)");
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "error interno / técnico envuelto.o(code 500)");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "💥 Error inesperado (500) ");
        } finally {
            JOptionPane.showMessageDialog(null, " Operacion finalizada");
        }

    }

    public ReserveModel searchReserve(int id) {
        try {
            
            ReserveModel reserve = reserveService.searchReserve(id);
            JOptionPane.showMessageDialog(null, "✅ Solicitud procesada exitosamente (Código 200)");
            return reserve;
        } catch (NotFoundException e) {
            JOptionPane.showMessageDialog(null, " Recurso inexistente (404)");
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "error interno / técnico envuelto (code 500)");
        } finally {
            JOptionPane.showMessageDialog(null, " Operacion finalizada");
        }

        return null;
    }

    public List<ReserveModel> listReserve(Integer id_room, LocalTime start_time, LocalTime end_time) {
        try {
            List<ReserveModel> reserve =reserveService.listReserve(id_room, start_time, end_time);
            JOptionPane.showMessageDialog(null, "✅ Solicitud procesada exitosamente (Código 200)");
            return reserve;
        } catch (BadRequestException e) {
            JOptionPane.showMessageDialog(null, "datos inválidos o faltantes (code 400)");
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "error interno / técnico envuelto.(code 500)");
        } finally {
            JOptionPane.showMessageDialog(null, " Operacion finalizada");
        }

        return null;
    }

    public void cancelReserve(int id) {
        try {
            reserveService.cancelReserve(id);
            JOptionPane.showMessageDialog(null, "✅ Solicitud procesada exitosamente (Código 200)");
        } catch (NotFoundException e) {
            JOptionPane.showMessageDialog(null, " Recurso inexistente (404)");
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(null, "error interno / técnico envuelto.(code 500)");
        } finally {
            JOptionPane.showMessageDialog(null, " Operacion finalizada");
        }
    }
}
