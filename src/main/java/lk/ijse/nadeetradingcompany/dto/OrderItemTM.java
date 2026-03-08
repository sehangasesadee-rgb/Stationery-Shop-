package lk.ijse.nadeetradingcompany.dto;

public class OrderItemTM {

    private String itemId;
    private String description;
    private int qty;
    private double unitPrice;
    private double total;

    public OrderItemTM() {
    }

    public OrderItemTM(String itemId, String description, int qty, double unitPrice, double total) {
        this.itemId = itemId;
        this.description = description;
        this.qty = qty;
        this.unitPrice = unitPrice;
        this.total = total;
    }

    // Getters
    public String getItemId() {

        return itemId;
    }

    public String getDescription() {

        return description;
    }

    public int getQty() {

        return qty;
    }

    public double getUnitPrice() {

        return unitPrice;
    }

    public double getTotal() {

        return total;
    }

    // Setters
    public void setItemId(String itemId) {

        this.itemId = itemId;
    }

    public void setDescription(String description) {

        this.description = description;
    }

    public void setQty(int qty) {

        this.qty = qty;
    }

    public void setUnitPrice(double unitPrice) {

        this.unitPrice = unitPrice;
    }

    public void setTotal(double total) {

        this.total = total;
    }

    @Override
    public String toString() {
        return "OrderItemTM{"
                + "itemId='" + itemId + '\''
                + ", description='" + description + '\''
                + ", qty=" + qty
                + ", unitPrice=" + unitPrice
                + ", total=" + total
                + '}';
    }
}
