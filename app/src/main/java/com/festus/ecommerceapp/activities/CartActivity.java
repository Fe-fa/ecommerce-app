package com.festus.ecommerceapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.adapters.MyCartAdapter;
import com.festus.ecommerceapp.models.MyCartModel;

import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {
    Toolbar toolbar;
    RecyclerView recyclerView;
    MyCartAdapter cartAdapter;
    List<MyCartModel> cartModelList;
    DBHelper db;
    TextView totalPriceText;

    Button buyNow, continueShopping;
    LinearLayout emptyCartLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        db = DBHelper.getInstance(this);

        toolbar = findViewById(R.id.my_cart_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerView = findViewById(R.id.cart_rec);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartModelList = new ArrayList<>();

        cartAdapter = new MyCartAdapter(this, cartModelList, db, this::onItemDeleted);
        recyclerView.setAdapter(cartAdapter);

        buyNow = findViewById(R.id.buy_now);
        totalPriceText = findViewById(R.id.total_price_text);
        continueShopping = findViewById(R.id.continue_shopping);
        emptyCartLayout = findViewById(R.id.empty_cart_layout);

        buyNow.setOnClickListener(v -> {
            if (cartModelList.isEmpty()) {
                Toast.makeText(CartActivity.this,
                        "Your cart is empty!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Calculate grand total
            int grandTotal = 0;
            for (MyCartModel item : cartModelList) {
                grandTotal += item.getTotalPrice();
            }
            Intent intent = new Intent(CartActivity.this, AddressActivity.class);
            intent.putExtra("amount", String.valueOf(grandTotal));
            startActivity(intent);
        });
        continueShopping.setOnClickListener(v -> {
            Intent intent = new Intent(CartActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        loadCart();
    }
    private void loadCart() {
        cartModelList.clear();

        List<MyCartModel> itemsFromDB = db.getAllCartItems();
        if (itemsFromDB != null) {
            cartModelList.addAll(itemsFromDB);
        }
        cartAdapter.notifyDataSetChanged();

        if (cartModelList.isEmpty()) {
            emptyCartLayout.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
            buyNow.setVisibility(View.GONE);
            totalPriceText.setVisibility(View.GONE);
        } else {
            emptyCartLayout.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            buyNow.setVisibility(View.VISIBLE);
            totalPriceText.setVisibility(View.VISIBLE);
            updateGrandTotal();
        }
    }
    private void updateGrandTotal() {
        int grandTotal = 0;
        for (MyCartModel item : cartModelList) {
            grandTotal += item.getTotalPrice();
        }
        totalPriceText.setText("Total Price: Ksh " + grandTotal);
    }
    private void onItemDeleted() {
        loadCart();
        invalidateOptionsMenu();
    }
}