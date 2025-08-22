package org.example.back.pojo;

public class User {
    private String userPhoneNumber;
    private String password;
    private String idNumber;
    private String email;
    private String realName;
    private String userType;
    private String gender;
    private String address;

    // Getters and Setters
    public User(){

    }

    public User(String userPhoneNumber, String password, String idNumber, String email, String realName, String userType, String gender, String address){
        this.userPhoneNumber = userPhoneNumber;
        this.password = password;
        this.idNumber = idNumber;
        this.email = email;
        this.realName = realName;
        this.userType = userType;
        this.gender = gender;
        this.address = address;
    }

    public String getUserPhoneNumber() {
        return userPhoneNumber;
    }

    public void setUserPhoneNumber(String userPhoneNumber) {
        this.userPhoneNumber = userPhoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idCardNumber) {
        this.idNumber = idCardNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

