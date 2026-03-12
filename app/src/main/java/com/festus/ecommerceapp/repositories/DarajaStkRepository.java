package com.festus.ecommerceapp.repositories;

import android.util.Base64;

import com.festus.ecommerceapp.network.DarajaStkAPI;
import com.festus.ecommerceapp.network.RetrofitClient;
import com.festus.ecommerceapp.network.StkPushRequest;
import com.festus.ecommerceapp.network.StkPushResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Response;

public class DarajaStkRepository {

    private static final String BUSINESS_SHORT_CODE = "174379";
    private static final String PASS_KEY = "bfb279f9aa9bdbcf158e97dd71a467cd2e0c893059b10f78e6b72ada1ed2c919";
    private final DarajaStkAPI api;

    public DarajaStkRepository() {
        api = RetrofitClient.getRetrofitInstance().create(DarajaStkAPI.class);
    }
    public Response<StkPushResponse> pushStk(String token, String phone, String amount) throws IOException {
        String timestamp = getTimestamp();
        String password = generatePassword(timestamp);

        StkPushRequest request = new StkPushRequest(
                BUSINESS_SHORT_CODE,
                password,
                timestamp,
                "CustomerPayBillOnline",
                amount,
                phone,
                BUSINESS_SHORT_CODE,
                phone,
                "https://example.com/callback",
                "Confirm",
                "Confirm Payment"
        );
        Call<StkPushResponse> call = api.stkPush("Bearer " + token, request);
        return call.execute(); // blocking call
    }
    public Call<StkPushResponse> pushStkAsync(String token, String phone, String amount) {
        String timestamp = getTimestamp();
        String password = generatePassword(timestamp);

        StkPushRequest request = new StkPushRequest(
                BUSINESS_SHORT_CODE,
                password,
                timestamp,
                "CustomerPayBillOnline",
                amount,
                phone,
                BUSINESS_SHORT_CODE,
                phone,
                "https://example.com/callback",
                "Confirm",
                "Confirm Payment"
        );

        return api.stkPush("Bearer " + token, request);
    }
    private String getTimestamp() {
        return new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
    }
    private String generatePassword(String timestamp) {
        String data = BUSINESS_SHORT_CODE + PASS_KEY + timestamp;
        return Base64.encodeToString(data.getBytes(), Base64.NO_WRAP);
    }
}