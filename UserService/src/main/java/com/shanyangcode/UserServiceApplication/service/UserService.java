package com.shanyangcode.UserServiceApplication.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.shanyangcode.UserServiceApplication.model.User;
import com.shanyangcode.UserServiceApplication.model.dto.UserLoginCodeRequest;
import com.shanyangcode.UserServiceApplication.model.dto.UserLoginPasswordRequest;
import com.shanyangcode.UserServiceApplication.model.dto.UserRegisterRequest;
import com.shanyangcode.UserServiceApplication.model.vo.LoginAndRegisterResponse;
import com.shanyangcode.UserServiceApplication.model.vo.TokenResponse;

public interface UserService extends IService<User> {

    void sendCaptcha(String targetEmail);

    LoginAndRegisterResponse register(UserRegisterRequest userRegisterRequest);

    LoginAndRegisterResponse loginPassword(UserLoginPasswordRequest userLoginPasswordRequest);

    LoginAndRegisterResponse loginCode(UserLoginCodeRequest userLoginCodeRequest);

    boolean logout(String userId);

    TokenResponse refreshToken(String refreshToken);
}