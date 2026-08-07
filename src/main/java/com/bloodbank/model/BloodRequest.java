package com.bloodbank.model;
public class BloodRequest {
    private int id; private String bloodGroup; private String hospital; private String city;
    private String urgency; private String contact; private int postedBy; private String postedDate; private boolean fulfilled;
    // getters and setters
    public int getId() { return id; } public void setId(int id) { this.id = id; }
    public String getBloodGroup() { return bloodGroup; } public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public String getHospital() { return hospital; } public void setHospital(String hospital) { this.hospital = hospital; }
    public String getCity() { return city; } public void setCity(String city) { this.city = city; }
    public String getUrgency() { return urgency; } public void setUrgency(String urgency) { this.urgency = urgency; }
    public String getContact() { return contact; } public void setContact(String contact) { this.contact = contact; }
    public int getPostedBy() { return postedBy; } public void setPostedBy(int postedBy) { this.postedBy = postedBy; }
    public String getPostedDate() { return postedDate; } public void setPostedDate(String postedDate) { this.postedDate = postedDate; }
    public boolean isFulfilled() { return fulfilled; } public void setFulfilled(boolean fulfilled) { this.fulfilled = fulfilled; }
}
