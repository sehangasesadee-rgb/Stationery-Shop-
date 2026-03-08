package lk.ijse.nadeetradingcompany.dto;

public class CustomerDTO {
    private int cus_id;
    private int user_id;
    private String name;
    private String phone;
    private String email;

    public CustomerDTO() {}

    public CustomerDTO(int cus_id, int user_id, String name, String phone, String email) {
        this.cus_id = cus_id;
        this.user_id = user_id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public int getCus_id() {
        return cus_id;
    }
    public void setCus_id(int cus_id) {
        this.cus_id = cus_id;
    }
    public int getUser_id() {
        return user_id;
    }
    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}