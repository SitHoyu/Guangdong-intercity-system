package org.example.back.mapper;

import org.apache.ibatis.annotations.*;
import org.example.back.pojo.Passenger;
import org.example.back.pojo.User;

import java.util.List;

@Mapper
public interface UserMapper {
    // 根据手机号查询用户
    @Select("select * from user where user_phone_number = #{userPhoneNumber}")
    @Results({
            @Result(property = "userPhoneNumber", column = "user_phone_number"),
            @Result(property = "idNumber", column = "id_number"),
            @Result(property = "realName", column = "real_name"),
            @Result(property = "password", column = "password"),
            @Result(property = "userType", column = "user_type")
    })
    User findUserByPhoneNumber(String userPhoneNumber);

    // 添加用户
    @Insert("insert into user(user_phone_number, id_number, real_name, password, user_type) values(#{userPhoneNumber}, #{idNumber}, #{realName}, #{passwordMd5}, #{userType})")
    void addUser(String userPhoneNumber, String idNumber, String realName, String passwordMd5, Integer userType);

    // 更新用户信息
    @Update("update user set id_number = #{idNumber}, real_name = #{realName}, address = #{address}, user_type = #{userType}, email = #{email}, gender = #{gender} where user_phone_number = #{userPhoneNumber}")
    void updateUserInfo(User user);

    // 根据手机号和身份证号查询乘客
    @Select("select * from passenger where user_phone_number = #{userPhoneNumber} and passenger_id = #{passengerId}")
    Passenger findUserByPhoneNumberAndId(String userPhoneNumber, String passengerId);

    // 添加乘客
    @Insert("insert into passenger(passenger_id, user_phone_number, passenger_name, passenger_phone_number, passenger_type) values(#{passengerId}, #{userPhoneNumber}, #{passengerName}, #{passengerPhoneNumber}, #{passengerType})")
    void addPassenger(String userPhoneNumber, String passengerId, String passengerName, String passengerPhoneNumber, String passengerType);

    // 获取乘客
    @Select("select * from passenger where user_phone_number = #{userPhoneNumber}")
    @Results({
            @Result(property = "passengerId", column = "passenger_id"),
            @Result(property = "userPhoneNumber", column = "user_phone_number"),
            @Result(property = "passengerName", column = "passenger_name"),
            @Result(property = "passengerPhoneNumber", column = "passenger_phone_number"),
            @Result(property = "passengerType", column = "passenger_type")
    })
    List<Passenger> getPassenger(String userPhoneNumber);

    // 更新乘客信息
    @Update("update passenger set passenger_name = #{passengerName}, passenger_phone_number = #{passengerPhoneNumber}, passenger_type = #{passengerType} where passenger_id = #{passengerId} and user_phone_number = #{userPhoneNumber}")
    void updatePassengerInfo(Passenger passenger);

    // 删除乘客
    @Delete("delete from passenger where passenger_id = #{passengerId} and user_phone_number = #{userPhoneNumber}")
    void deletePassenger(String passengerId, String userPhoneNumber);
}
