package com.festus.ecommerceapp.activities;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.network.AccessToken;
import com.festus.ecommerceapp.network.StkPushResponse;
import com.festus.ecommerceapp.repositories.DarajaRepository;
import com.festus.ecommerceapp.repositories.DarajaStkRepository;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PaymentActivity extends AppCompatActivity {
    private double amount = 0;
    private Toolbar toolbar;
    private TextView subTotal, discount, shipping, total;
    private Button paymentBtn;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        // Toolbar setup
        toolbar = findViewById(R.id.payment_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        amount = getIntent().getDoubleExtra("amount", 0);

        subTotal = findViewById(R.id.sub_total);
        discount = findViewById(R.id.discount_amt);
        shipping = findViewById(R.id.shipping_amt);
        total = findViewById(R.id.total_amt);
        paymentBtn = findViewById(R.id.pay_btn);

        db = DBHelper.getInstance(this);

        subTotal.setText(String.format("%.0f Ksh", amount));
        discount.setText("0 Ksh");
        shipping.setText("0 Ksh");
        total.setText(String.format("%.0f Ksh", amount));

        paymentBtn.setOnClickListener(v -> {
            String phone = getIntent().getStringExtra("phone");
            String address = getIntent().getStringExtra("address");

            if (phone == null || phone.isEmpty()) {
                Toast.makeText(PaymentActivity.this, "No phone number found", Toast.LENGTH_SHORT).show();
                return;
            }

            if (amount <= 0) {
                Toast.makeText(PaymentActivity.this, "Invalid amount", Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(PaymentActivity.this)
                    .setTitle("Confirm Payment")
                    .setMessage("Are you sure you want to pay:\n\n" +
                            "📱 Phone: " + phone + "\n" +
                            "💰 Amount: " + String.format("%.0f Ksh", amount))
                    .setPositiveButton("OK", (dialog, which) -> {
                        paymentMethod(phone, address, String.valueOf((int) amount));
                    })
                    .setNegativeButton("Cancel", (dialog, which) -> {
                        Toast.makeText(PaymentActivity.this, "Payment cancelled", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    })
                    .show();
        });
    }

    private void paymentMethod(String phone, String address, String amount) {
        final Activity activity = PaymentActivity.this;

        Toast.makeText(activity, "Processing M-PESA payment...", Toast.LENGTH_SHORT).show();

        Call<AccessToken> tokenCall = new DarajaRepository().getAccessTokenAsync();
        tokenCall.enqueue(new Callback<AccessToken>() {
            @Override
            public void onResponse(Call<AccessToken> call, Response<AccessToken> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String token = response.body().getAccessToken();

                    Call<StkPushResponse> stkCall =
                            new DarajaStkRepository().pushStkAsync(token, phone, amount);

                    stkCall.enqueue(new Callback<StkPushResponse>() {
                        @Override
                        public void onResponse(Call<StkPushResponse> call, Response<StkPushResponse> resp) {
                            if (resp.isSuccessful() && resp.body() != null) {
                                String userId = "user_001";
                                String date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());
                                String status = "Pending";
                                boolean success = db.insertOrder(userId, address, phone,
                                        Double.parseDouble(amount), date, status);

                                if (success) {
                                    db.clearCart();
                                    Toast.makeText(activity, "Order placed successfully!", Toast.LENGTH_LONG).show();
                                    SQLiteDatabase database = db.getReadableDatabase();
                                    Cursor cursor = database.rawQuery("SELECT last_insert_rowid()", null);
                                    int orderId = -1;
                                    if (cursor.moveToFirst()) {
                                        orderId = cursor.getInt(0);
                                    }
                                    cursor.close();
                                    Intent intent = new Intent(activity, MainActivity.class);
                                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    startActivity(intent);
                                    finish();
                                } else {
                                    Toast.makeText(activity, "Failed to save order", Toast.LENGTH_LONG).show();
                                }
                            } else {
                                Toast.makeText(activity,
                                        "Payment failed: " + resp.message(),
                                        Toast.LENGTH_LONG).show();
                            }
                        }

                        @Override
                        public void onFailure(Call<StkPushResponse> call, Throwable t) {
                            Toast.makeText(activity,
                                    "Network error: " + t.getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
                } else {
                    Toast.makeText(activity,
                            "Failed to fetch token: " + response.message(),
                            Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<AccessToken> call, Throwable t) {
                Toast.makeText(activity,
                        "Token error: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}