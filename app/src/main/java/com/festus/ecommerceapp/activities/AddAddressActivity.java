package com.festus.ecommerceapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.festus.ecommerceapp.R;

public class AddAddressActivity extends AppCompatActivity {
    EditText name, address, city, postalCode, phoneNumber;
    Toolbar toolbar;
    Button addAddressBtn, deleteAddressBtn;
    DBHelper db;
    int addressId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_address);

        toolbar = findViewById(R.id.add_address_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
        db = DBHelper.getInstance(this);
        name = findViewById(R.id.ad_name);
        address = findViewById(R.id.ad_address);
        city = findViewById(R.id.ad_city);
        postalCode = findViewById(R.id.ad_code);
        phoneNumber = findViewById(R.id.ad_phone);
        addAddressBtn = findViewById(R.id.ad_add_address);
        deleteAddressBtn = findViewById(R.id.ad_delete_address);
        Intent intent = getIntent();
        if (intent.hasExtra("addressId")) {
            addressId = intent.getIntExtra("addressId", -1);
            name.setText(intent.getStringExtra("name"));
            address.setText(intent.getStringExtra("address"));
            city.setText(intent.getStringExtra("city"));
            postalCode.setText(intent.getStringExtra("postalCode"));
            phoneNumber.setText(intent.getStringExtra("phoneNumber"));
            addAddressBtn.setText("Update Address");
            deleteAddressBtn.setVisibility(Button.VISIBLE);
        } else {
            deleteAddressBtn.setVisibility(Button.GONE);
        }
        addAddressBtn.setOnClickListener(v -> {
            String userName = name.getText().toString().trim();
            String userAddress = address.getText().toString().trim();
            String userCity = city.getText().toString().trim();
            String userCode = postalCode.getText().toString().trim();
            String userNumber = phoneNumber.getText().toString().trim();

            String finalAddress = userName + ", " + userCity + ", " + userAddress + ", " + userCode + ", " + userNumber;

            boolean success;
            if (addressId == -1) {
                long result = db.insertAddress(userName, userAddress, userCity, userCode, userNumber, finalAddress);
                success = result != -1;
                Toast.makeText(this, success ? "Address Added Successfully" : "Failed to Add Address", Toast.LENGTH_SHORT).show();
            } else {
                success = db.updateAddress(addressId, userName, userAddress, userCity, userCode, userNumber, finalAddress);
                Toast.makeText(this, success ? "Address Updated Successfully" : "Failed to Update Address", Toast.LENGTH_SHORT).show();
            }
            if (success) {
                Intent backIntent = new Intent(this, AddressActivity.class);
                backIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(backIntent);
                finish();
            }
        });
        deleteAddressBtn.setOnClickListener(v -> {
            if (addressId != -1) {
                boolean deleted = db.deleteAddress(addressId);
                Toast.makeText(this, deleted ? "Address Deleted Successfully" : "Failed to Delete Address", Toast.LENGTH_SHORT).show();
                if (deleted) {
                    Intent backIntent = new Intent(this, AddressActivity.class);
                    backIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(backIntent);
                    finish();
                }
            }
        });
    }
}