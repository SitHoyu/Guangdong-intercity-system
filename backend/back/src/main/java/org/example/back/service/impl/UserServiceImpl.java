package org.example.back.service.impl;

import org.example.back.mapper.UserMapper;
import org.example.back.pojo.Passenger;
import org.example.back.pojo.User;
import org.example.back.service.UserService;
import org.example.back.utils.Md5Util;
import org.example.back.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Override
    public void register(String userPhoneNumber, String idNumber, String realName, String password) {
        int userType = 1;
        String passwordMd5 = Md5Util.getMD5String(password);
        userMapper.addUser(userPhoneNumber, idNumber, realName, passwordMd5, userType);
    }

    @Override
    public User findUserByPhoneNumber(String userPhoneNumber) {
        System.out.println("userPhoneNumber(service层): " + userPhoneNumber);
        return userMapper.findUserByPhoneNumber(userPhoneNumber);
    }

    @Override
    public void updateUserInfo(User user) {
        userMapper.updateUserInfo(user);
    }

    @Override
    public Passenger findUserByPhoneNumberAndId(String userPhoneNumber, String passengerId) {
        return userMapper.findUserByPhoneNumberAndId(userPhoneNumber, passengerId);
    }

    @Override
    public void addPassenger(String userPhoneNumber, String passengerId, String passengerName, String passengerPhoneNumber, String passengerType) {
        //System.out.println("passengerPhoneNUmber(service)" + passengerPhoneNumber);
        userMapper.addPassenger(userPhoneNumber, passengerId, passengerName, passengerPhoneNumber, passengerType);
    }

    @Override
    public List<Passenger> getPassenger(String userPhoneNumber) {
        return userMapper.getPassenger(userPhoneNumber);
    }

    @Override
    public void updatePassengerInfo(Passenger passenger) {
        userMapper.updatePassengerInfo(passenger);
    }

    @Override
    public void deletePassenger(String passengerId) {
        Map<String, Object> m = ThreadLocalUtil.get();
        String userPhoneNumber = (String) m.get("userPhoneNumber");
        userMapper.deletePassenger(passengerId, userPhoneNumber);
    }
}
