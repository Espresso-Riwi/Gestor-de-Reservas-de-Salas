package service;

import dao.Reserve.ReserveRepository;
import error.DataAccessException;
import error.ServiceException;
import model.Reserve;

import java.util.List;

public class ReserveService {

    private final ReserveRepository reserveRepository;

    public ReserveService(ReserveRepository reserveRepository) {
        this.reserveRepository = reserveRepository;
    }

    public Reserve insert(Reserve reserve){
        try {
            return reserveRepository.insert(reserve);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to create reserve: " + e.getMessage(), e);
        }
    }

    public Reserve findById(int id){
        try {
            return reserveRepository.findById(id);
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to get reserve by id: " + e.getMessage(), e);
        }
    }

    public List<Reserve> findAll(){
        try {
            return reserveRepository.findAll();
        } catch (DataAccessException e) {
            throw new ServiceException("Failed to get all reserves: " + e.getMessage(), e);
        }
    }
}
