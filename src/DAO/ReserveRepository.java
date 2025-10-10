package DAO;
import Model.ReserveModel;
import java.util.ArrayList;
public interface ReserveRepository {
     
    void createReserve(ReserveModel reserveModel);
    ReserveModel searchReserve(int id_reserve);
    ArrayList<ReserveModel> listReserve();
    void cancelReserve(int id_reserve);
    
    
}
