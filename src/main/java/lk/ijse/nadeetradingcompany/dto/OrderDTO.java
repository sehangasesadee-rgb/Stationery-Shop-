package lk.ijse.nadeetradingcompany.dto;

import java.util.ArrayList;

public class OrderDTO {
    private String orderId;
    private String customerId;
    private String date;
    private ArrayList<OrderDetailsDTO> orderDetails;

    public OrderDTO(String orderId, String customerId, String date, ArrayList<OrderDetailsDTO> orderDetails) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.date = date;
        this.orderDetails = orderDetails;
    }

    public String getOrderId() {
        return orderId;
    }
    public String getCustomerId() {
        return customerId;
    }
    public String getDate() {
        return date;
    }
    public ArrayList<OrderDetailsDTO> getOrderDetails() {
        return orderDetails;
    }
}