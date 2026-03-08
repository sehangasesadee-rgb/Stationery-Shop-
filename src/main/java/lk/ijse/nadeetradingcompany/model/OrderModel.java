package lk.ijse.nadeetradingcompany.model;

import lk.ijse.nadeetradingcompany.db.DBConnection;
import lk.ijse.nadeetradingcompany.dto.OrderDTO;
import lk.ijse.nadeetradingcompany.dto.OrderDetailsDTO;
import lk.ijse.nadeetradingcompany.util.CrudUtil;
import java.sql.Connection;
import java.sql.SQLException;

public class OrderModel {

    public boolean placeOrder(OrderDTO dto) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();

        try {
            connection.setAutoCommit(false);


            boolean isOrderSaved = CrudUtil.execute("INSERT INTO orders VALUES(?,?,?)",
                    dto.getOrderId(), dto.getCustomerId(), dto.getDate());

            if (isOrderSaved) {
                for (OrderDetailsDTO details : dto.getOrderDetails()) {

                    boolean isDetailSaved = CrudUtil.execute("INSERT INTO order_details VALUES(?,?,?,?)",
                            dto.getOrderId(), details.getItemId(), details.getQty(), details.getUnitPrice());

                    if (!isDetailSaved) { connection.rollback(); return false; }


                    boolean isItemUpdated = CrudUtil.execute("UPDATE item SET qty = qty - ? WHERE item_id = ?",
                            details.getQty(), details.getItemId());

                    if (!isItemUpdated) { connection.rollback(); return false; }
                }

                connection.commit();
                return true;
            }
            connection.rollback();
            return false;
        } finally {
            connection.setAutoCommit(true);
        }
    }
}