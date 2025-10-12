package DAO;
import Model.ReserveModel;
import errors.DataAccesException;

import java.util.ArrayList;
public interface ReserveRepository {
     
    void createReserve(ReserveModel reserveModel) throws DataAccesException;
    ReserveModel searchReserve(int id_reserve) throws DataAccesException;
    ArrayList<ReserveModel> listReserve() throws DataAccesException;
    void cancelReserve(int id_reserve) throws DataAccesException;
    
    
}
