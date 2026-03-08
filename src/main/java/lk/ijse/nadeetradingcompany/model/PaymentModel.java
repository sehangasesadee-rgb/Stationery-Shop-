package lk.ijse.nadeetradingcompany.model;

import lk.ijse.nadeetradingcompany.dto.PaymentDTO;
import lk.ijse.nadeetradingcompany.util.CrudUtil;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PaymentModel {

    public boolean savePayment(PaymentDTO dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO payment VALUES(?,?,?,?,?)",
                dto.getPaymentId(), dto.getOrderId(), dto.getAmount(), dto.getDate(), dto.getMethod());
    }

    public ArrayList<PaymentDTO> getAllPayments() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT * FROM payment");
        ArrayList<PaymentDTO> payments = new ArrayList<>();
        while (rst.next()) {
            payments.add(new PaymentDTO(rst.getString(1), rst.getString(2), rst.getDouble(3), rst.getString(4), rst.getString(5)));
        }
        return payments;
    }
}
