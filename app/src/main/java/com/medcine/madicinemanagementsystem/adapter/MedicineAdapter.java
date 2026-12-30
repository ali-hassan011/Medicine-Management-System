package com.medcine.madicinemanagementsystem.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.medcine.madicinemanagementsystem.R;
import com.medcine.madicinemanagementsystem.model.Medicine;

import java.util.List;

public class MedicineAdapter extends RecyclerView.Adapter<MedicineAdapter.MedicineViewHolder> {

    private List<Medicine> medicineList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Medicine medicine);
    }

    public MedicineAdapter(List<Medicine> medicineList, OnItemClickListener listener) {
        this.medicineList = medicineList;
        this.listener = listener;
    }

    public void updateList(List<Medicine> newList) {
        this.medicineList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MedicineViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_medicine, parent, false);
        return new MedicineViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MedicineViewHolder holder, int position) {
        Medicine medicine = medicineList.get(position);
        holder.tvName.setText(medicine.getName());
        holder.tvDosage.setText("Dosage: " + medicine.getDosage());
        holder.tvQuantity.setText("Qty: " + medicine.getQuantity());
        holder.tvExpiry.setText("Exp: " + medicine.getExpiryDate());
        holder.tvCategory.setText(medicine.getCategory());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(medicine);
        });
    }

    @Override
    public int getItemCount() {
        return medicineList.size();
    }

    public static class MedicineViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDosage, tvCategory, tvExpiry, tvQuantity;

        public MedicineViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvMedicineName);
            tvDosage = itemView.findViewById(R.id.tvDosage);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvExpiry = itemView.findViewById(R.id.tvExpiry);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
        }
    }
}
