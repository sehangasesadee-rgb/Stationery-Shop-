package lk.ijse.nadeetradingcompany.model;

import lk.ijse.nadeetradingcompany.db.DBConnection;
import lk.ijse.nadeetradingcompany.dto.UserDTO;
import java.sql.*;
import java.util.ArrayList;

public class UserModel {

    public String getNextUserId() throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT userId FROM user ORDER BY userId DESC LIMIT 1";
        PreparedStatement pstm = connection.prepareStatement(sql);
        ResultSet rst = pstm.executeQuery();

        if (rst.next()) {
            String lastId = rst.getString(1);
            int idNum = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("U%03d", idNum);
        }
        return "U001";
    }

    public boolean saveUser(UserDTO dto) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO user VALUES(?,?,?,?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, dto.getUserId());
        pstm.setString(2, dto.getUsername());
        pstm.setString(3, dto.getPassword());
        pstm.setString(4, dto.getEmail());
        return pstm.executeUpdate() > 0;
    }

    //  Update User
    public boolean updateUser(UserDTO dto) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "UPDATE user SET username=?, password=?, email=? WHERE userId=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, dto.getUsername());
        pstm.setString(2, dto.getPassword());
        pstm.setString(3, dto.getEmail());
        pstm.setString(4, dto.getUserId());
        return pstm.executeUpdate() > 0;
    }

    //  Delete User
    public boolean deleteUser(String userId) throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "DELETE FROM user WHERE userId=?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, userId);
        return pstm.executeUpdate() > 0;
    }

    public ArrayList<UserDTO> getAllUsers() throws SQLException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM user";
        ResultSet rst = connection.prepareStatement(sql).executeQuery();

        ArrayList<UserDTO> userList = new ArrayList<>();
        while (rst.next()) {
            userList.add(new UserDTO(
                    rst.getString(1),
                    rst.getString(2),
                    rst.getString(3),
                    rst.getString(4)
            ));
        }
        return userList;
    }
}