package com.festus.ecommerceapp.activities;

import android.os.Build;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.adapters.ShowAllAdapter;
import com.festus.ecommerceapp.models.ShowAllModel;

import java.util.ArrayList;
import java.util.List;

public class ShowAllActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ShowAllAdapter showAllAdapter;
    private List<ShowAllModel> showAllModelList;

    private Toolbar toolbar;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show_all);

        String type = getIntent().getStringExtra("type");

        toolbar = findViewById(R.id.show_all_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());
        db = DBHelper.getInstance(this);

        recyclerView = findViewById(R.id.show_all_rec);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        showAllModelList = new ArrayList<>();
        showAllAdapter = new ShowAllAdapter(this, showAllModelList);
        recyclerView.setAdapter(showAllAdapter);

        loadProducts(type);
    }

    private void loadProducts(String type) {
        List<ShowAllModel> products;
        if (type == null || type.trim().isEmpty()) {

            products = db.getAllProducts();
        } else {
            products = db.getProductsByType(type.toLowerCase());
        }
        showAllModelList.clear();
        if (products != null && !products.isEmpty()) {
            showAllModelList.addAll(products);
        }
        showAllAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (toolbar != null) {
                toolbar.setTooltipText(null);
            }
            if (recyclerView != null) {
                recyclerView.setTooltipText(null);
            }
        }
    }
}