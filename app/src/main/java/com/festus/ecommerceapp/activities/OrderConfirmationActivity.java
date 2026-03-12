package com.festus.ecommerceapp.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.festus.ecommerceapp.R;

public class OrderConfirmationActivity extends AppCompatActivity {

    private TextView orderMessage;
    private Toolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_confirmation);

        toolbar = findViewById(R.id.confirmation_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
        orderMessage = findViewById(R.id.order_message);
        orderMessage.setText("🎉 Your order has been placed successfully");
    }
}