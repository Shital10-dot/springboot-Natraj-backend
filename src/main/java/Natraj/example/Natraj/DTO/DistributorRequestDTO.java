package Natraj.example.Natraj.DTO;

import java.util.List;

public class DistributorRequestDTO {

    private String name;
    private String email;
    private String mobileNo;
    private String password;
    private String address;
    private Boolean status;
    private List<Long> theaterIds;

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public String getPassword() {
        return password;
    }

    public String getAddress() {
        return address;
    }

    public Boolean getStatus() {
        return status;
    }

    public List<Long> getTheaterIds() {
        return theaterIds;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public void setTheaterIds(List<Long> theaterIds) {
        this.theaterIds = theaterIds;
    }
}