package com.festus.ecommerceapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.activities.DBHelper;
import com.festus.ecommerceapp.models.MyCartModel;

import java.util.List;

public class MyCartAdapter extends RecyclerView.Adapter<MyCartAdapter.ViewHolder> {
    private Context context;
    private List<MyCartModel> myCartModelList;
    private DBHelper db;
    private OnItemDeletedListener listener;

    public MyCartAdapter(Context context, List<MyCartModel> myCartModelList, DBHelper db, OnItemDeletedListener listener) {
        this.context = context;
        this.myCartModelList = myCartModelList;
        this.db = db;
        this.listener = listener;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.my_cart_item, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public int getItemCount() {
        return myCartModelList.size();
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MyCartModel model = myCartModelList.get(position);

        holder.date.setText(model.getCurrentDate());
        holder.time.setText(model.getCurrentTime());
        holder.price.setText("KES " + model.getProductPrice());
        holder.name.setText(model.getProductName());
        holder.quantity.setText(String.valueOf(model.getTotalQuantity()));
        holder.totalPrice.setText("KES " + model.getTotalPrice());

        holder.deleteBtn.setOnClickListener(v -> {
            boolean deleted = db.deleteCartItem(model.getId());
            if (deleted) {
                myCartModelList.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, myCartModelList.size());
                Toast.makeText(context, "Item removed from cart", Toast.LENGTH_SHORT).show();
                if (listener != null) {
                    listener.onItemDeleted();
                }
            } else {
                Toast.makeText(context, "Failed to remove item", Toast.LENGTH_SHORT).show();
            }
        });
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView date, time, price, name, quantity, totalPrice;
        ImageButton deleteBtn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            date = itemView.findViewById(R.id.current_date);
            time = itemView.findViewById(R.id.current_time);
            price = itemView.findViewById(R.id.product_price);
            name = itemView.findViewById(R.id.product_name);
            quantity = itemView.findViewById(R.id.total_quantity);
            totalPrice = itemView.findViewById(R.id.total_price);
            deleteBtn = itemView.findViewById(R.id.delete_cart_item);
        }
    }
    public interface OnItemDeletedListener {
        void onItemDeleted();
    }
}