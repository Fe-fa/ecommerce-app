package com.festus.ecommerceapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.adapters.AddressAdapter;
import com.festus.ecommerceapp.models.AddressModel;
import com.festus.ecommerceapp.models.NewProductsModel;
import com.festus.ecommerceapp.models.PopularProductsModel;
import com.festus.ecommerceapp.models.ShowAllModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AddressActivity extends AppCompatActivity implements AddressAdapter.SelectedAddress {
    private Button addAddress, paymentBtn;
    private RecyclerView recyclerView;
    private List<AddressModel> addressModelList;
    private AddressAdapter adapter;
    private DBHelper db;
    private Toolbar toolbar;

    private String mAddress;
    private String mPhone;
    private int mAddressId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address);

        toolbar = findViewById(R.id.address_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
        Object object = getIntent().getSerializableExtra("item");
        String cartAmount = getIntent().getStringExtra("amount");
        db = DBHelper.getInstance(this);
        recyclerView = findViewById(R.id.address_recycler);
        paymentBtn = findViewById(R.id.payment_btn);
        addAddress = findViewById(R.id.add_address_btn);

        recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        addressModelList = new ArrayList<>();
        adapter = new AddressAdapter(this, addressModelList, this); // ✅ use activity context
        recyclerView.setAdapter(adapter);

        addressModelList.addAll(db.getAllAddresses());
        adapter.notifyDataSetChanged();
        paymentBtn.setOnClickListener(v -> {
            double amount = 0.0;
            if (object instanceof NewProductsModel) {
                amount = ((NewProductsModel) object).getPrice();
            } else if (object instanceof PopularProductsModel) {
                amount = ((PopularProductsModel) object).getPrice();
            } else if (object instanceof ShowAllModel) {
                amount = ((ShowAllModel) object).getPrice();
            }
            if (cartAmount != null) {
                try {
                    amount = Double.parseDouble(cartAmount);
                } catch (NumberFormatException e) {
                    amount = 0.0;
                }
            }

            if (mPhone == null || mPhone.isEmpty()) {
                Toast.makeText(
                        AddressActivity.this,
                        Html.fromHtml("<font color='#ff5ccb'>Please select an address first</font>"),
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            Intent intent = new Intent(AddressActivity.this, PaymentActivity.class);
            intent.putExtra("phone", mPhone);
            intent.putExtra("address", mAddress);
            intent.putExtra("amount", amount);
            startActivity(intent);
        });

        addAddress.setOnClickListener(v -> {
            startActivity(new Intent(AddressActivity.this, AddAddressActivity.class));
        });
    }

    @Override
    public void selectedAddress(AddressModel selectedAddress) {
        mAddressId = selectedAddress.getId();
        mAddress   = selectedAddress.getFullAddress();
        mPhone     = selectedAddress.getPhoneNumber();
    }
    public void openEditAddress(AddressModel selectedAddress) {
        Intent intent = new Intent(AddressActivity.this, AddAddressActivity.class);
        intent.putExtra("addressId", selectedAddress.getId());
        intent.putExtra("name", selectedAddress.getName());
        intent.putExtra("address", selectedAddress.getAddress());
        intent.putExtra("city", selectedAddress.getCity());
        intent.putExtra("postalCode", selectedAddress.getPostalCode());
        intent.putExtra("phoneNumber", selectedAddress.getPhoneNumber());
        startActivity(intent);
    }
}