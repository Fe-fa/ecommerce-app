package com.festus.ecommerceapp.network;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;

public interface DarajaAPIToken {

    @GET("oauth/v1/generate?grant_type=client_credentials")
    Call<AccessToken> getAccessToken(
            @Header("Authorization") String auth
    );
}