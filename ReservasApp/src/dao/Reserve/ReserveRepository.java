package dao.Reserve;

import model.Reserve;

import java.util.List;

public interface ReserveRepository {
    List<Reserve> getAllReserves();
    void createReserve();
    Reserve getReserveById();
    void cancelReserve();
}
