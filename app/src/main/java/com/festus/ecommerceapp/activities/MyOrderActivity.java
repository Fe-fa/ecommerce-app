package com.festus.ecommerceapp.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.adapters.OrderAdapter;
import com.festus.ecommerceapp.models.OrderModel;

import java.util.List;

public class MyOrderActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private OrderAdapter orderAdapter;

    Toolbar toolbar;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_order);

        db = DBHelper.getInstance(this);

        toolbar = findViewById(R.id.my_order_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        recyclerView = findViewById(R.id.orders_recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<OrderModel> orders = db.getAllOrders();
        orderAdapter = new OrderAdapter(this, orders);
        recyclerView.setAdapter(orderAdapter);
    }
}