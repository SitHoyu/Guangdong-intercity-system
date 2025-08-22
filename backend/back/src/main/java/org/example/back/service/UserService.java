package org.example.back.service;

import org.example.back.pojo.Passenger;
import org.example.back.pojo.User;

import java.util.List;

public interface UserService {
    // 用户注册
    void register(String userPhoneNumber, String idNumber, String realName, String password);

    // 根据手机号查询用户
    User findUserByPhoneNumber(String userPhoneNumber);

    // 更新用户信息
    void updateUserInfo(User user);

    // 根据手机号和身份证号查询用户
    Passenger findUserByPhoneNumberAndId(String userPhoneNumber, String passengerId);

    // 添加乘客
    void addPassenger(String userPhoneNumber, String passengerId, String passengerName, String passengerPhoneNumber, String passengerType);

    // 查询乘客
    List<Passenger> getPassenger(String userPhoneNumber);

    // 更新乘客信息
    void updatePassengerInfo(Passenger passenger);

    // 删除乘客
    void deletePassenger(String passengerId);

    //User findByUsername(String username);
}
