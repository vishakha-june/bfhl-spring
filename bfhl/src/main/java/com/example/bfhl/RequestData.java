package com.example.bfhl;

import java.util.List;

public class RequestData {
    private List<Object> data;
    private String userId;          // optional - if caller provides
    private String email;           // optional
    private String rollNumber;      // optional

    public List<Object> getData() { return data; }
    public void setData(List<Object> data) { this.data = data; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
}
