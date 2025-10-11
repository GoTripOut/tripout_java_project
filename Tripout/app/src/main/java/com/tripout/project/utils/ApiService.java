package com.tripout.project.utils;

import com.tripout.project.models.AuthRequest;
import com.tripout.project.models.AuthResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @POST("user_validation")
    Call<AuthResponse> validateUser(@Body AuthRequest authRequest);
}
