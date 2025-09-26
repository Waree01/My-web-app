package model;

import java.io.Serializable;
import java.util.List;

public class TakoyakiOrder implements Serializable {
    private int qty;
    private List<String> fillings;
    private List<String> sauces;

    // เพิ่มฟิลด์สำหรับข้อมูลลูกค้า
    private String customerName;
    private String phone;
    private String address;
    private String pickupTime; // เก็บเป็น String รูปแบบ HH:mm

    public TakoyakiOrder(int qty, List<String> fillings, List<String> sauces,
                         String customerName, String phone, String address, String pickupTime) {
        this.qty = qty;
        this.fillings = fillings;
        this.sauces = sauces;
        this.customerName = customerName;
        this.phone = phone;
        this.address = address;
        this.pickupTime = pickupTime;
    }

    // getter
    public int getQty() { return qty; }
    public List<String> getFillings() { return fillings; }
    public List<String> getSauces() { return sauces; }
    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getPickupTime() { return pickupTime; }

    // setter
    public void setQty(int qty) { this.qty = qty; }
    public void setFillings(List<String> fillings) { this.fillings = fillings; }
    public void setSauces(List<String> sauces) { this.sauces = sauces; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
    public void setPickupTime(String pickupTime) { this.pickupTime = pickupTime; }

    @Override
    public String toString() {
        return "qty=" + qty +
               ", fillings=" + fillings +
               ", sauces=" + sauces +
               ", customerName=" + customerName +
               ", phone=" + phone +
               ", address=" + address +
               ", pickupTime=" + pickupTime;
    }
}
