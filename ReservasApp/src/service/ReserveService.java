package service;

import dao.Reserve.ReserveRepository;
import model.Reserve;

import java.util.List;

public class ReserveService {

    private ReserveRepository reserveRepository;

    public ReserveService(ReserveRepository reserveRepository) {
        this.reserveRepository = reserveRepository;
    }

    public Reserve insert(Reserve reserve){
        return reserveRepository.insert(reserve);
    }

    public Reserve findById(int id){
        return reserveRepository.findById(id);
    }

    public List<Reserve> findAll(){
        return reserveRepository.findAll();
    }
}
