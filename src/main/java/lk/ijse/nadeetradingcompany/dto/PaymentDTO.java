package lk.ijse.nadeetradingcompany.dto;

public class PaymentDTO {

    private String paymentId;
    private String orderId;
    private double amount;
    private String date;
    private String method;

    public PaymentDTO() {
    }

    public PaymentDTO(String paymentId, String orderId, double amount, String date, String method) {
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.date = date;
        this.method = method;
    }

    // Getters and Setters
    public String getPaymentId() {

        return paymentId;
    }

    public void setPaymentId(String paymentId) {

        this.paymentId = paymentId;
    }

    public String getOrderId() {

        return orderId;
    }

    public void setOrderId(String orderId) {

        this.orderId = orderId;
    }

    public double getAmount() {

        return amount;
    }

    public void setAmount(double amount) {

        this.amount = amount;
    }

    public String getDate() {

        return date;
    }

    public void setDate(String date) {

        this.date = date;
    }

    public String getMethod() {

        return method;
    }

    public void setMethod(String method) {

        this.method = method;
    }
}
