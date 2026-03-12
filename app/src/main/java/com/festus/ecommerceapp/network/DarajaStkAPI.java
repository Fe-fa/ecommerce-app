package com.festus.ecommerceapp.network;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface DarajaStkAPI {
    @POST("mpesa/stkpush/v1/processrequest")
    Call<StkPushResponse> stkPush(
            @Header("Authorization") String auth,
            @Body StkPushRequest request
    );
}