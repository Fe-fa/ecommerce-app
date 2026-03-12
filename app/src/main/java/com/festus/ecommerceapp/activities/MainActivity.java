package com.festus.ecommerceapp.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.fragments.HomeFragment;

public class MainActivity extends AppCompatActivity {

    Fragment homeFragment;
    Toolbar toolbar, greetingToolbar;
    DBHelper db;
     TextView cartBadge;
    TextView greetingText;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        greetingToolbar = findViewById(R.id.greeting_toolbar);
        greetingText = greetingToolbar.findViewById(R.id.greeting_text);

        db = DBHelper.getInstance(this);
        sharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE);
        String email = sharedPreferences.getString("email", null);
        if (email != null) {
            String userName = db.getUserName(email);
            if (userName != null) {
                greetingText.setText("Hi " + userName);
            } else {
                greetingText.setText("Hi Guest");
            }
        } else {
            greetingText.setText("Hi Guest");
        }
        toolbar = findViewById(R.id.home_toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_baseline_menu_24);
        }
        homeFragment = new HomeFragment();
        loadFragment(homeFragment);


        android.app.ProgressDialog progressDialog = new android.app.ProgressDialog(this);
        progressDialog.setTitle("Welcome To My ECommerce App");
        progressDialog.setMessage("Please wait...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        new android.os.Handler().postDelayed(progressDialog::dismiss, 3000);
    }
    private void loadFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.home_container, fragment);
        transaction.commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        MenuItem cartItem = menu.findItem(R.id.menu_my_cart);
        View cartActionView = cartItem.getActionView();

        cartBadge = cartActionView.findViewById(R.id.cart_badge);
        updateCartBadge();

        cartActionView.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, CartActivity.class));
        });
        MenuItem ordersItem = menu.findItem(R.id.menu_my_orders);
        if (ordersItem != null) {
            ordersItem.setOnMenuItemClickListener(item -> {
                startActivity(new Intent(MainActivity.this, MyOrderActivity.class));
                return true;
            });
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_logout) {
            startActivity(new Intent(MainActivity.this, RegistrationActivity.class));
            finish();
        }
        return true;
    }
    public void updateCartBadge() {
        if (cartBadge != null) {
            int count = db.getCartCount();
            if (count > 0) {
                cartBadge.setText(String.valueOf(count));
                cartBadge.setVisibility(View.VISIBLE);
            } else {
                cartBadge.setVisibility(View.GONE);
            }
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        updateCartBadge();
    }
}