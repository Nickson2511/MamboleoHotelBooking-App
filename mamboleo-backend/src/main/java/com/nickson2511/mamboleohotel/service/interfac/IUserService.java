package com.nickson2511.mamboleohotel.service.interfac;

import com.nickson2511.mamboleohotel.dto.LoginRequest;
import com.nickson2511.mamboleohotel.dto.Response;
import com.nickson2511.mamboleohotel.entity.User;

public interface IUserService {
    Response register(User user);

    Response login(LoginRequest loginRequest);

    Response getAllUsers();

    Response getUserBookingHistory(String userId);

    Response deleteUser(String userId);

    Response getUserById(String userId);

    Response getMyInfo(String email);
}
