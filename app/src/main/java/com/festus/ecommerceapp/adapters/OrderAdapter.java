package com.festus.ecommerceapp.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.models.OrderModel;
import java.util.List;
public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {
    private Context context;
    private List<OrderModel> orderList;
    public OrderAdapter(Context context, List<OrderModel> orderList) {
        this.context = context;
        this.orderList = orderList;
    }
    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.order_item, parent, false);
        return new OrderViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        OrderModel order = orderList.get(position);


        holder.orderId.setText(String.valueOf(order.getId()));
        holder.orderUser.setText(order.getUserId());
        holder.orderAddress.setText(order.getAddress());
        holder.orderPhone.setText(order.getPhone());
        holder.orderTotal.setText(order.getTotalAmount() + " KES");
        holder.orderDate.setText(order.getDate());


        holder.orderStatus.setText(order.getStatus());

        switch (order.getStatus().toLowerCase()) {
            case "paid":
                holder.orderStatus.setTextColor(Color.parseColor("#4CAF50"));
                break;
            case "processing":
                holder.orderStatus.setTextColor(Color.parseColor("#FF9800"));
                break;
            case "shipped":
                holder.orderStatus.setTextColor(Color.parseColor("#2196F3"));
                break;
            case "delivered":
                holder.orderStatus.setTextColor(Color.parseColor("#2E7D32"));
                break;
            case "cancelled":
                holder.orderStatus.setTextColor(Color.parseColor("#F44336"));
                break;
            default:
                holder.orderStatus.setTextColor(Color.parseColor("#9E9E9E"));
                break;
        }
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView orderId, orderUser, orderAddress, orderPhone, orderTotal, orderStatus, orderDate;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            orderId = itemView.findViewById(R.id.order_id);
            orderUser = itemView.findViewById(R.id.order_user);
            orderAddress = itemView.findViewById(R.id.order_address);
            orderPhone = itemView.findViewById(R.id.order_phone);
            orderTotal = itemView.findViewById(R.id.order_total);
            orderStatus = itemView.findViewById(R.id.order_status);
            orderDate = itemView.findViewById(R.id.order_date);
        }
    }
}