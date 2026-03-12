package com.festus.ecommerceapp.network;

import com.google.gson.annotations.SerializedName;

public class StkPushResponse {

    @SerializedName("MerchantRequestID")
    private String merchantRequestId;

    @SerializedName("CheckoutRequestID")
    private String checkoutRequestId;

    @SerializedName("ResponseCode")
    private String responseCode;
    @SerializedName("ResponseDescription")
    private String responseDescription;
    @SerializedName("CustomerMessage")
    private String customerMessage;
    public String getMerchantRequestId() {
        return merchantRequestId;
    }

    public String getCheckoutRequestId() {
        return checkoutRequestId;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public String getResponseDescription() {
        return responseDescription;
    }

    public String getCustomerMessage() {
        return customerMessage;
    }

    public void setMerchantRequestId(String merchantRequestId) {
        this.merchantRequestId = merchantRequestId;
    }

    public void setCheckoutRequestId(String checkoutRequestId) {
        this.checkoutRequestId = checkoutRequestId;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public void setResponseDescription(String responseDescription) {
        this.responseDescription = responseDescription;
    }

    public void setCustomerMessage(String customerMessage) {
        this.customerMessage = customerMessage;
    }
}