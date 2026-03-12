package com.festus.ecommerceapp.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.festus.ecommerceapp.R;
import com.festus.ecommerceapp.models.AddressModel;
import com.festus.ecommerceapp.activities.AddressActivity; // ✅ import to call openEditAddress()

import java.util.List;

public class AddressAdapter extends RecyclerView.Adapter<AddressAdapter.ViewHolder> {
    private Context context;
    private List<AddressModel> addressModelList;
    private SelectedAddress selectedAddress;

    private RadioButton selectedRadioBtn;

    public AddressAdapter(Context context, List<AddressModel> addressModelList, SelectedAddress selectedAddress) {
        this.context = context;
        this.addressModelList = addressModelList;
        this.selectedAddress = selectedAddress;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.address_item, parent, false));
    }
    @Override
    public void onBindViewHolder(@NonNull AddressAdapter.ViewHolder holder, int position) {
        AddressModel currentAddress = addressModelList.get(position);

        holder.address.setText(currentAddress.getFullAddress());
        holder.radioButton.setChecked(currentAddress.isSelect());
        holder.radioButton.setOnClickListener(v -> {
            updateSelection(currentAddress, holder.radioButton);
        });
        holder.itemView.setOnClickListener(v -> {
            if (context instanceof AddressActivity) {
                ((AddressActivity) context).openEditAddress(currentAddress);
            }
        });
    }
    @Override
    public int getItemCount() {
        return addressModelList.size();
    }
    private void updateSelection(AddressModel currentAddress, RadioButton radioButton) {
        for (AddressModel address : addressModelList) {
            address.setSelect(false);
        }
        currentAddress.setSelect(true);
        if (selectedRadioBtn != null) {
            selectedRadioBtn.setChecked(false);
        }
        selectedRadioBtn = radioButton;
        selectedRadioBtn.setChecked(true);
        selectedAddress.selectedAddress(currentAddress);
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView address;
        RadioButton radioButton;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            address = itemView.findViewById(R.id.address_add);
            radioButton = itemView.findViewById(R.id.select_address);
        }
    }
    public interface SelectedAddress {
        void selectedAddress(AddressModel addressModel);
    }
}