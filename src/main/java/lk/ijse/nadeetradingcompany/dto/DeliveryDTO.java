package lk.ijse.nadeetradingcompany.dto;

public class DeliveryDTO {
    private String deliveryId;
    private String orderId;
    private String status;
    private String address;

    public DeliveryDTO(String deliveryId, String orderId, String status, String address) {
        this.deliveryId = deliveryId;
        this.orderId = orderId;
        this.status = status;
        this.address = address;
    }


    public String getDeliveryId() {
        return deliveryId;
    }
    public String getOrderId() {
        return orderId;
    }
    public String getStatus() {
        return status;
    }
    public String getAddress() {
        return address;
    }
}