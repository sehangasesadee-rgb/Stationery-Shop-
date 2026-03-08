package lk.ijse.nadeetradingcompany.dto;

public class OrderDetailsDTO {
    private String orderId;
    private String itemId;
    private int qty;
    private double unitPrice;

    public OrderDetailsDTO(String orderId, String itemId, int qty, double unitPrice) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.qty = qty;
        this.unitPrice = unitPrice;
    }

    public String getOrderId() {
        return orderId;
    }
    public String getItemId() {
        return itemId;
    }
    public int getQty() {
        return qty;
    }
    public double getUnitPrice() {
        return unitPrice;
    }
}