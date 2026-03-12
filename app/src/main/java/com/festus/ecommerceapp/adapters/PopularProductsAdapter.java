package com.festus.ecommerceapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.activities.DetailedActivity;
import com.festus.ecommerceapp.models.PopularProductsModel;

import java.util.List;

public class PopularProductsAdapter extends RecyclerView.Adapter<PopularProductsAdapter.ViewHolder> {
    private Context context;
    private List<PopularProductsModel> popularProductsModellist;
    public PopularProductsAdapter(Context context, List<PopularProductsModel> list) {
        this.context = context;
        this.popularProductsModellist = list;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.popular_items, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        PopularProductsModel product = popularProductsModellist.get(position);

        Glide.with(context).load(product.getImg_url()).into(holder.popularImg);
        holder.name.setText(product.getName());
        holder.price.setText(String.valueOf(product.getPrice()));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int pos = holder.getAdapterPosition();
                if (pos != RecyclerView.NO_POSITION) {

                    Intent intent = new Intent(context, DetailedActivity.class);
                    intent.putExtra("detailed", popularProductsModellist.get(pos));
                    context.startActivity(intent);
                }
            }
        });
    }


    @Override
    public int getItemCount() {
        return popularProductsModellist != null ? popularProductsModellist.size() : 0;
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView popularImg;
        TextView name;
        TextView price;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            popularImg = itemView.findViewById(R.id.all_img);
            name = itemView.findViewById(R.id.all_product_name);
            price = itemView.findViewById(R.id.all_price);
        }
    }
}
