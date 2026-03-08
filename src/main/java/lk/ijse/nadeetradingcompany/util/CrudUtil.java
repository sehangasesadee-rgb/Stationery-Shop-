package lk.ijse.nadeetradingcompany.util;

import lk.ijse.nadeetradingcompany.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CrudUtil {

    public static <T> T execute(String sql, Object... obj) throws SQLException, ClassNotFoundException {

        Connection connection = DBConnection.getInstance().getConnection();
        PreparedStatement pstm = connection.prepareStatement(sql);

        for (int i = 0; i < obj.length; i++) {
            pstm.setObject((i + 1), obj[i]);
        }

        if (sql.startsWith("SELECT") || sql.startsWith("select")) {
            ResultSet resultSet = pstm.executeQuery();
            return (T) resultSet;
        } else {
            int result = pstm.executeUpdate();
            return (T) (Boolean) (result > 0);
        }
    }
}
