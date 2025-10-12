package Service;

import errors.*;
import DAO.ReserveIMP;
import Model.ReserveModel;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

public class ReserveService {

    private final ReserveIMP reserveIMP = new ReserveIMP();

    public void createReserve(ReserveModel reserveModel) {
        try {
            // Validaciones de negocio
            if (reserveModel.getId_room() <= 0 ||
                reserveModel.getDate() == null ||
                reserveModel.getStart_time() == null ||
                reserveModel.getEnd_time() == null ||
                reserveModel.getOrganize() == null ||
                reserveModel.getOrganize().isEmpty()) {
                throw new BadRequestException("Missing required data for reservation.");
            }

            if (reserveModel.getStart_time().isAfter(reserveModel.getEnd_time())) {
                throw new ConflictException("Start time cannot be after end time.");
            }

            ReserveModel existing = reserveIMP.searchReserve(reserveModel.getId_reserve());
            if (existing != null) {
                throw new ConflictException("A reservation with this ID already exists.");
            }

            if (reserveIMP.hasConflict(reserveModel)) {
                throw new ConflictException("There is already a reservation in that room and time.");
            }

            reserveIMP.createReserve(reserveModel);

        } catch (DataAccesException e) {
            throw new ServiceException("Database error while creating reservation.", e);
        } finally {
            System.out.println("📘 Operation finished: create reservation.\n");
        }
    }

    public ReserveModel searchReserve(int id) {
        try {
            ReserveModel reserveModel = reserveIMP.searchReserve(id);
            if (reserveModel == null) {
                throw new NotFoundException("Reservation not found.");
            }
            return reserveModel;
        } catch (DataAccesException e) {
            throw new ServiceException("Database error while searching reservation.", e);
        } finally {
            System.out.println("📘 Operation finished: search reservation.\n");
        }
    }

    public List<ReserveModel> listReserve(Integer id_room, LocalTime start_time, LocalTime end_time) {
        try {
            List<ReserveModel> reserves = reserveIMP.listReserve();
            return reserves.stream()
                    .filter(r -> (id_room == null || r.getId_room() == id_room))
                    .filter(r -> (start_time == null || !r.getStart_time().isBefore(start_time)))
                    .filter(r -> (end_time == null || !r.getEnd_time().isAfter(end_time)))
                    .collect(Collectors.toList());
        } catch (DataAccesException e) {
            throw new ServiceException("Database error while listing reservations.", e);
        } finally {
            System.out.println("📘 Operation finished: list reservations.\n");
        }
    }

    public void cancelReserve(int id) {
        try {
            ReserveModel reserve = reserveIMP.searchReserve(id);
            if (reserve == null) {
                throw new NotFoundException("No reservation found with that ID.");
            }

            reserveIMP.cancelReserve(id);

        } catch (DataAccesException e) {
            throw new ServiceException("Database error while cancelling reservation.", e);
        } finally {
            System.out.println("📘 Operation finished: cancel reservation.\n");
        }
    }
}
