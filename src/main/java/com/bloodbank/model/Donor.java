package com.bloodbank.model;
public class Donor {
    private int id; private int userId; private String bloodGroup;
    private String contact; private String address; private String lastDonationDate; private boolean available;
    // getters and setters
    public int getId() { return id; } public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; } public void setUserId(int userId) { this.userId = userId; }
    public String getBloodGroup() { return bloodGroup; } public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public String getContact() { return contact; } public void setContact(String contact) { this.contact = contact; }
    public String getAddress() { return address; } public void setAddress(String address) { this.address = address; }
    public String getLastDonationDate() { return lastDonationDate; } public void setLastDonationDate(String lastDonationDate) { this.lastDonationDate = lastDonationDate; }
    public boolean isAvailable() { return available; } public void setAvailable(boolean available) { this.available = available; }
}
