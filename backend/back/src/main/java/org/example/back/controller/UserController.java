package org.example.back.controller;

import org.example.back.pojo.Passenger;
import org.example.back.pojo.Result;
import org.example.back.pojo.User;
import org.example.back.service.UserService;
import org.example.back.utils.JwtUtil;
import org.example.back.utils.Md5Util;
import org.example.back.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Result register(String userPhoneNumber, String idNumber, String realName, String password) {
        User u = userService.findUserByPhoneNumber(userPhoneNumber);
        if(u != null){
            return Result.parameterFail("该手机号已注册");
        }else{
            userService.register(userPhoneNumber, idNumber, realName, password);
        }
        return Result.success();
    }

    @PostMapping("/login")
    public Result<String> login(String userPhoneNumber, String password) {
        System.out.println("userPhoneNumber: " + userPhoneNumber);
        //根据用户名查询用户
        User loginUser = userService.findUserByPhoneNumber(userPhoneNumber);

        if(loginUser == null){
            return Result.parameterFail("用户名不存在");
        }

        //判断密码是否正确(数据库中的密码是加密的)
        String passwordMd5 = Md5Util.getMD5String(password);
        if(!loginUser.getPassword().equals(passwordMd5)){
            return Result.parameterFail("密码错误");
        }else{
            //登陆成功
            //生成token
            Map<String, Object> claims = new HashMap<>();
            claims.put("userPhoneNumber", loginUser.getUserPhoneNumber());

            claims.put("password", loginUser.getPassword());
            String token = JwtUtil.genToken(claims);
            return Result.success(token);
        }
    }

    @GetMapping("/userinfo")
    public Result<User> getUserInfo(@RequestHeader(name="Authorization") String token){
        Map<String, Object> m = ThreadLocalUtil.get();
        String userPhoneNumber = (String) m.get("userPhoneNumber");
        System.out.println(userPhoneNumber);
        User user = userService.findUserByPhoneNumber(userPhoneNumber);
        if(user == null){
            return Result.fail("用户不存在");
        }
        return Result.success(user);
    }

    @PutMapping("/update")
    public Result updateUserInfo(@RequestBody @Validated User user){
        userService.updateUserInfo(user);
        return Result.success();
    }

    @PostMapping("/addpassenger")
    public Result addPassenger(String userPhoneNumber, String passengerId, String passengerName,
                               String passengerPhoneNumber, String passengerType){
        // 判断是否有某一用户重复创建某一乘客
        Passenger passenger = userService.findUserByPhoneNumberAndId(userPhoneNumber, passengerId);
        if(passenger != null){
            return Result.fail("该乘客已存在");
        }else{
            //System.out.println("passengerPhoneNUmber(controller)" + passengerPhoneNumber);
            userService.addPassenger(userPhoneNumber, passengerId, passengerName, passengerPhoneNumber, passengerType);
        }
    	return Result.success();
    }

    @GetMapping("/getpassenger")
    public Result<List<Passenger>> getPassenger(@RequestHeader(name="Authorization") String token){
        Map<String, Object> m = ThreadLocalUtil.get();
        String userPhoneNumber = (String) m.get("userPhoneNumber");
        List<Passenger> passengerList = userService.getPassenger(userPhoneNumber);
        return Result.success(passengerList);
    }

    @PutMapping("/updatepassengerinfo")
    public Result updatePassengerInfo(@RequestBody Passenger passenger){
        userService.updatePassengerInfo(passenger);
        return Result.success();
    }

    @DeleteMapping("/deletepassenger")
    public Result deletePassenger(String passengerId){
    	userService.deletePassenger(passengerId);
    	return Result.success();
    }
}
