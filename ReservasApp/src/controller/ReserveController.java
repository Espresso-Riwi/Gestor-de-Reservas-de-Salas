package controller;

import error.BadRequestException;
import error.NotFoundException;
import error.ServiceException;
import http.HttpResponse;
import model.Reserve;
import service.ReserveService;
import util.Validations;

import java.sql.Time;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

public class ReserveController {

    private final ReserveService reserveService;

    public ReserveController(ReserveService reserveService) {
        this.reserveService = reserveService;
    }

    public Map<String, Object> createReserve(String room, LocalDate date, LocalTime start_Time, LocalTime end_Time, String userDni) {
        try{
            if (room == null || date == null || start_Time == null || end_Time == null || userDni == null ||
                    !Validations.isPositive(room) ||
                    !Validations.isInteger(room) ||
                    !Validations.isPositive(userDni) ||
                    !Validations.isInteger(userDni)
            ){
                throw new BadRequestException("Invalid or missing data");
            }

            if (!Validations.roomExist(room)){
                throw new NotFoundException("Room with this number doesn't exist");
            }

            if (!Validations.validateTime(start_Time, end_Time)){
                throw new BadRequestException("The start time needs to be before end time");
            }

            if (!Validations.userExist(userDni)){
                throw new NotFoundException("A user with that DNI does not exist");
            }

            Time newStart_Time = Time.valueOf(start_Time);
            Time newEnd_Time = Time.valueOf(end_Time);
            Date newDate = Date.valueOf(date);

            Reserve reserve = new Reserve(room, newDate, newStart_Time, newEnd_Time, userDni);

            Reserve created = reserveService.insert(reserve);
            if (created != null){
                return HttpResponse.buildResponse("Reserve was created successfully", 201);
            }else{
                throw new ServiceException("There is a problem with the server");
            }
        } catch (BadRequestException | NotFoundException | ServiceException e) {
            int status = HttpResponse.getStatusCode(e);
            return HttpResponse.buildResponse(e.getMessage(), status);
        } catch (Exception e) {
            return HttpResponse.buildResponse("Internal server error", 500);
        }
    }

    public Map<String, Object> getAllReserves() {
        try {
            List<Reserve> reserves = reserveService.findAll();

            if (reserves == null || reserves.isEmpty()) {
                return HttpResponse.buildResponse("No reserves found", 204);
            }

            return HttpResponse.buildResponse(reserves, 200);
        } catch (Exception e) {
            return HttpResponse.buildResponse("Internal server error", 500);
        }
    }
}
