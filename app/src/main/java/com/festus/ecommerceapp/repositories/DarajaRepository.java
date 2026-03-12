package com.festus.ecommerceapp.repositories;

import android.util.Base64;

import com.festus.ecommerceapp.network.AccessToken;
import com.festus.ecommerceapp.network.DarajaAPIToken;
import com.festus.ecommerceapp.network.RetrofitClient;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Response;

public class DarajaRepository {

    private static final String CONSUMER_KEY = "POye4Tkx7IpSQ52n9MYZ54r7029Iqybpk4WVDLH3EGTsCqlG";
    private static final String CONSUMER_SECRET = "kHJQz3hsDKcSwLlxBuWplkU7oOFfse7HBZGLCSRGrhG70jRdRLMTLd5fBer2auqY";

    private final DarajaAPIToken api;
    public DarajaRepository() {
        api = RetrofitClient.getRetrofitInstance().create(DarajaAPIToken.class);
    }
    public String getAccessToken() throws IOException {
        String keys = CONSUMER_KEY + ":" + CONSUMER_SECRET;
        String auth = "Basic " + Base64.encodeToString(keys.getBytes(), Base64.NO_WRAP);

        Call<AccessToken> call = api.getAccessToken(auth);
        Response<AccessToken> response = call.execute();

        if (response.isSuccessful() && response.body() != null) {
            return response.body().getAccessToken();
        } else {
            throw new IOException("Failed to get access token: " + response.message());
        }
    }
    public Call<AccessToken> getAccessTokenAsync() {
        String keys = CONSUMER_KEY + ":" + CONSUMER_SECRET;
        String auth = "Basic " + Base64.encodeToString(keys.getBytes(), Base64.NO_WRAP);

        return api.getAccessToken(auth);
    }
}