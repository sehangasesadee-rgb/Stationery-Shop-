package lk.ijse.nadeetradingcompany.model;

import lk.ijse.nadeetradingcompany.dto.SupplierDTO;
import lk.ijse.nadeetradingcompany.util.CrudUtil;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SupplierModel {

    public boolean saveSupplier(SupplierDTO dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO Supplier (Sup_name, Sup_con_no, Sup_email) VALUES(?,?,?)",
                dto.getSupplierName(), dto.getContact(), dto.getEmail());
    }


    public boolean updateSupplier(SupplierDTO dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE Supplier SET Sup_name=?, Sup_con_no=?, Sup_email=? WHERE Sup_id=?",
                dto.getSupplierName(), dto.getContact(), dto.getEmail(), dto.getSupplierId());
    }


    public boolean deleteSupplier(String supplierId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM Supplier WHERE Sup_id=?", supplierId);
    }


    public ArrayList<SupplierDTO> getAllSuppliers() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT * FROM Supplier");
        ArrayList<SupplierDTO> supplierList = new ArrayList<>();
        while (rst.next()) {
            supplierList.add(new SupplierDTO(
                    rst.getString("Sup_id"),
                    rst.getString("Sup_name"),
                    rst.getString("Sup_con_no"),
                    rst.getString("Sup_email")
            ));
        }
        return supplierList;
    }
}