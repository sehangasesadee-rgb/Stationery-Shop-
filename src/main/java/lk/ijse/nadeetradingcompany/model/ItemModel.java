package lk.ijse.nadeetradingcompany.model;

import lk.ijse.nadeetradingcompany.dto.ItemDTO;
import lk.ijse.nadeetradingcompany.util.CrudUtil;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ItemModel {

    public ArrayList<ItemDTO> getAllItems() throws SQLException, ClassNotFoundException {
        ResultSet rst = CrudUtil.execute("SELECT * FROM item");
        ArrayList<ItemDTO> itemList = new ArrayList<>();
        while (rst.next()) {
            itemList.add(new ItemDTO(
                    rst.getString(1), // item_id
                    rst.getString(2), // name
                    rst.getDouble(4), // price
                    rst.getInt(3),    // qty
                    rst.getString(5)  // category_id
            ));
        }
        return itemList;
    }

    public boolean saveItem(ItemDTO dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("INSERT INTO item (name, qty, price, category_id) VALUES(?,?,?,?)",
                dto.getName(), dto.getQty(), dto.getPrice(), dto.getCategoryId());
    }

    public boolean updateItem(ItemDTO dto) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("UPDATE item SET name=?, qty=?, price=?, category_id=? WHERE item_id=?",
                dto.getName(), dto.getQty(), dto.getPrice(), dto.getCategoryId(), dto.getItemId());
    }

    public boolean deleteItem(String itemId) throws SQLException, ClassNotFoundException {
        return CrudUtil.execute("DELETE FROM item WHERE item_id=?", itemId);
    }
}