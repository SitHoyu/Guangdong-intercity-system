package org.example.back.pojo;

public class Passenger {
    private String passengerId; // 乘客身份证号，作为主键
    private String userPhoneNumber; // 用户电话号码，作为外键关联到user表
    private String passengerName; // 乘客真实姓名
    private String passengerPhoneNumber; // 乘客电话号码
    private String passengerType; // 乘客类型
    //private String address; // 地址

    // 无参构造函数
    public Passenger() {}

    // 全参构造函数
    public Passenger(String passengerId, String userPhoneNumber, String passengerName,
                     String passengerPhoneNumber, String passengerType) {
        this.passengerId = passengerId;
        this.userPhoneNumber = userPhoneNumber;
        this.passengerName = passengerName;
        this.passengerPhoneNumber = passengerPhoneNumber;
        this.passengerType = passengerType;
        //this.address = address;
    }

    // Getter 和 Setter 方法
    public String getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(String passengerId) {
        this.passengerId = passengerId;
    }

    public String getUserPhoneNumber() {
        return userPhoneNumber;
    }

    public void setUserPhoneNumber(String userPhoneNumber) {
        this.userPhoneNumber = userPhoneNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getPassengerPhoneNumber() {
        return passengerPhoneNumber;
    }

    public void setPassengerPhoneNumber(String passengerPhoneNumber) {
        this.passengerPhoneNumber = passengerPhoneNumber;
    }

    public String getPassengerType() {
        return passengerType;
    }

    public void setPassengerType(String passengerType) {
        this.passengerType = passengerType;
    }

//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }

    @Override
    public String toString() {
        return "Passenger{" +
                "passengerId='" + passengerId + '\'' +
                ", userPhoneNumber='" + userPhoneNumber + '\'' +
                ", passengerName='" + passengerName + '\'' +
                ", passengerPhoneNumber='" + passengerPhoneNumber + '\'' +
                ", passengerType='" + passengerType + '\'' +
                "," +
                '}';
    }
}