package com.example.th5_1150070003_nguyenlengocchau.API;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

import com.example.th5_1150070003_nguyenlengocchau.DTO.ApiResponse;
import com.example.th5_1150070003_nguyenlengocchau.DTO.LoginRequest;
import com.example.th5_1150070003_nguyenlengocchau.DTO.RegisterRequest;

public interface ApiService {

    @POST("api/users/register")
    Call<ApiResponse> register(@Body RegisterRequest request);

    @POST("api/users/login")
    Call<ApiResponse> login(@Body LoginRequest request);
}
