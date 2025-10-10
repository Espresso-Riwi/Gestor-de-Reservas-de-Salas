package Service;

import DAO.ReserveIMP;
import Model.ReserveModel;
import java.util.ArrayList;
public class ReserveService {
    ReserveIMP reserveIMP = new ReserveIMP();

    public void createReserve(ReserveModel reserveModel){
        reserveIMP.createReserve(reserveModel);
    }

    public ReserveModel searchReserve(int id){
        return reserveIMP.searchReserve(id);
    }

    public ArrayList<ReserveModel> listReserve(){
        return reserveIMP.listReserve();
    }

    public void cancelReserve(int id){
        reserveIMP.cancelReserve(id);
    }
}
