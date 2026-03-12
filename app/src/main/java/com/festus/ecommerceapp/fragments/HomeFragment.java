package com.festus.ecommerceapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.activities.DBHelper;
import com.festus.ecommerceapp.activities.ShowAllActivity;
import com.festus.ecommerceapp.adapters.CategoryAdapter;
import com.festus.ecommerceapp.adapters.NewProductsAdapter;
import com.festus.ecommerceapp.adapters.PopularProductsAdapter;
import com.festus.ecommerceapp.models.CategoryModel;
import com.festus.ecommerceapp.models.NewProductsModel;
import com.festus.ecommerceapp.models.PopularProductsModel;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    TextView catShowAll, newProductShowAll, popularShowAll;
    LinearLayout linearLayout;
    ProgressBar progressBar;
    RecyclerView catRecyclerview, newProductRecyclerview, popularRecyclerview;
    CategoryAdapter categoryAdapter;
    List<CategoryModel> categoryModelList;

    DBHelper db;
    List<NewProductsModel> newProductsModelList;
    NewProductsAdapter newProductsAdapter;
    List<PopularProductsModel> popularProductsModelList;
    PopularProductsAdapter popularProductsAdapter;

    public HomeFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_home, container, false);

        db = DBHelper.getInstance(getActivity());

        catRecyclerview = root.findViewById(R.id.rec_category);
        newProductRecyclerview = root.findViewById(R.id.new_product_rec);
        popularRecyclerview = root.findViewById(R.id.popular_rec);

        catShowAll = root.findViewById(R.id.category_see_all);
        newProductShowAll = root.findViewById(R.id.newProduct_see_all);
        popularShowAll = root.findViewById(R.id.popular_see_all);

        linearLayout = root.findViewById(R.id.home_layout);
        progressBar = root.findViewById(R.id.progress_bar);

        linearLayout.setVisibility(View.GONE);
        progressBar.setVisibility(View.VISIBLE);

        catShowAll.setOnClickListener(v -> startActivity(new Intent(getContext(), ShowAllActivity.class)));
        newProductShowAll.setOnClickListener(v -> startActivity(new Intent(getContext(), ShowAllActivity.class)));
        popularShowAll.setOnClickListener(v -> startActivity(new Intent(getContext(), ShowAllActivity.class)));

        ImageSlider imageSlider = root.findViewById(R.id.image_slider);
        List<SlideModel> slideModels = new ArrayList<>();
        slideModels.add(new SlideModel(R.drawable.banner1, "Discount on Shoes Items", ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.banner2, "Discount on Perfume", ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.banner3, "70% OFF", ScaleTypes.CENTER_CROP));
        imageSlider.setImageList(slideModels);

        categoryModelList = new ArrayList<>();
        categoryAdapter = new CategoryAdapter(getActivity(), categoryModelList);
        catRecyclerview.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
        catRecyclerview.setAdapter(categoryAdapter);

        newProductsModelList = new ArrayList<>();
        newProductsAdapter = new NewProductsAdapter(getActivity(), newProductsModelList);
        newProductRecyclerview.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
        newProductRecyclerview.setAdapter(newProductsAdapter);

        popularProductsModelList = new ArrayList<>();
        popularProductsAdapter = new PopularProductsAdapter(getActivity(), popularProductsModelList);
        popularRecyclerview.setLayoutManager(new LinearLayoutManager(getActivity(), LinearLayoutManager.HORIZONTAL, false));
        popularRecyclerview.setAdapter(popularProductsAdapter);

        new Handler().postDelayed(() -> {
            loadAllData();
            progressBar.setVisibility(View.GONE);
            linearLayout.setVisibility(View.VISIBLE);
        }, 2000);

        return root;
    }
    private void loadAllData() {
        categoryModelList.clear();
        List<CategoryModel> categoriesFromDB = db.getAllCategories();
        if (categoriesFromDB != null) categoryModelList.addAll(categoriesFromDB);
        categoryAdapter.notifyDataSetChanged();

        newProductsModelList.clear();
        List<NewProductsModel> productsFromDB = db.getAllNewProducts();
        if (productsFromDB != null) newProductsModelList.addAll(productsFromDB);
        newProductsAdapter.notifyDataSetChanged();

        popularProductsModelList.clear();
        List<PopularProductsModel> popularFromDB = db.getAllPopularProducts();
        if (popularFromDB != null) popularProductsModelList.addAll(popularFromDB);
        popularProductsAdapter.notifyDataSetChanged();
    }
}