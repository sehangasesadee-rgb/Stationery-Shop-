package lk.ijse.nadeetradingcompany.model;

import lk.ijse.nadeetradingcompany.db.DBConnection;
import lk.ijse.nadeetradingcompany.dto.CustomerDTO;
import lk.ijse.nadeetradingcompany.util.CrudUtil;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CustomerModel {

    public boolean addCustomer(CustomerDTO dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO customer (user_id, name, phone, email) VALUES(?,?,?,?)",
                dto.getUser_id(), dto.getName(), dto.getPhone(), dto.getEmail());
    }

    public boolean updateCustomer(CustomerDTO dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE customer SET user_id=?, name=?, phone=?, email=? WHERE cus_id=?",
                dto.getUser_id(), dto.getName(), dto.getPhone(), dto.getEmail(), dto.getCus_id());
    }

    public boolean deleteCustomer(int id) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM customer WHERE cus_id=?", id);
    }

    public ArrayList<CustomerDTO> getAllCustomer() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT * FROM customer");
        ArrayList<CustomerDTO> list = new ArrayList<>();
        while (rst.next()) {
            list.add(new CustomerDTO(rst.getInt(1), rst.getInt(2), rst.getString(3), rst.getString(4), rst.getString(5)));
        }
        return list;
    }
    public void printCustomerReports() throws SQLException, JRException {

        Connection conn = DBConnection.getInstance().getConnection();

        InputStream inputStream =
                getClass().getResourceAsStream("/report/ssd.jrxml");

        JasperReport jr = JasperCompileManager.compileReport(inputStream);

        JasperPrint jp = JasperFillManager.fillReport(jr, null, conn);

        JasperViewer jasperViewer = new JasperViewer(jp, false);
        jasperViewer.setVisible(true);
    }

    public CustomerDTO searchCustomer(int id) throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT * FROM customer WHERE cus_id=?", id);
        if (rst.next()) {
            return new CustomerDTO(rst.getInt(1), rst.getInt(2), rst.getString(3), rst.getString(4), rst.getString(5));
        }
        return null;
    }
}