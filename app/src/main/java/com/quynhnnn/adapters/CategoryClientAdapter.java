package com.quynhnnn.adapters;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import com.quynhnnn.k23411teapp.R;
import com.quynhnnn.models.Category;

import java.util.ArrayList;

public class CategoryClientAdapter extends RecyclerView.Adapter<CategoryClientAdapter.CategoryViewHolder> {

    private Context context;
    private ArrayList<Category> categories;
    private OnCategoryClickListener listener;
    private int selectedPosition = 0; // Default select first one (or All if we have one)

    public interface OnCategoryClickListener {
        void onCategoryClick(Category category);
    }

    public CategoryClientAdapter(Context context, ArrayList<Category> categories, OnCategoryClickListener listener) {
        this.context = context;
        this.categories = categories;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CategoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_client_category, parent, false);
        return new CategoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoryViewHolder holder, int position) {
        Category category = categories.get(position);
        holder.txtCategoryName.setText(category.getCategoryName());

        if (selectedPosition == position) {
            holder.cardCategory.setCardBackgroundColor(Color.parseColor("#E3F2FD")); // Light blue
            holder.cardCategory.setStrokeColor(Color.parseColor("#2196F3"));
            holder.txtCategoryName.setTextColor(Color.parseColor("#1976D2"));
        } else {
            holder.cardCategory.setCardBackgroundColor(Color.WHITE);
            holder.cardCategory.setStrokeColor(Color.parseColor("#DDDDDD"));
            holder.txtCategoryName.setTextColor(Color.parseColor("#333333"));
        }

        holder.itemView.setOnClickListener(v -> {
            int currentPosition = holder.getAdapterPosition();
            if (currentPosition != RecyclerView.NO_POSITION) {
                int previousSelected = selectedPosition;
                selectedPosition = currentPosition;
                notifyItemChanged(previousSelected);
                notifyItemChanged(selectedPosition);
                
                if (listener != null) {
                    listener.onCategoryClick(category);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return categories.size();
    }

    public static class CategoryViewHolder extends RecyclerView.ViewHolder {
        TextView txtCategoryName;
        MaterialCardView cardCategory;

        public CategoryViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCategoryName = itemView.findViewById(R.id.txtCategoryName);
            cardCategory = itemView.findViewById(R.id.cardCategory);
        }
    }
}
