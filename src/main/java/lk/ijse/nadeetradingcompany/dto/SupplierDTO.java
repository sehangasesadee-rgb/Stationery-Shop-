package lk.ijse.nadeetradingcompany.dto;

public class SupplierDTO {
    private String supplierId;
    private String supplierName;
    private String contact;
    private String email;

    public SupplierDTO(String supplierId, String supplierName, String contact, String email) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.contact = contact;
        this.email = email;
    }

    public String getSupplierId() {
        return supplierId;
    }
    public String getSupplierName() {
        return supplierName;
    }
    public String getContact() {
        return contact;
    }
    public String getEmail() {
        return email;
    }
}