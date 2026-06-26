package com.quynhnnn.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.quynhnnn.k23411teapp.R;
import com.quynhnnn.models.CartItem;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    private Context context;
    private ArrayList<CartItem> cartItems;
    private OnCartItemChangeListener listener;

    public interface OnCartItemChangeListener {
        void onCartItemRemoved(CartItem item);
    }

    public CartAdapter(Context context, ArrayList<CartItem> cartItems, OnCartItemChangeListener listener) {
        this.context = context;
        this.cartItems = cartItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cart, parent, false);
        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {
        CartItem item = cartItems.get(position);
        holder.txtCartProductName.setText(item.getProduct().getProductName());

        DecimalFormat df = new DecimalFormat("#,### đ");
        holder.txtCartProductPrice.setText("Giá: " + df.format(item.getProduct().getPrice()));
        
        holder.txtCartQuantity.setText("x" + item.getQuantity());

        holder.btnRemoveCartItem.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCartItemRemoved(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public void setCartItems(ArrayList<CartItem> cartItems) {
        this.cartItems = cartItems;
        notifyDataSetChanged();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {
        TextView txtCartProductName, txtCartProductPrice, txtCartQuantity;
        ImageView btnRemoveCartItem;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCartProductName = itemView.findViewById(R.id.txtCartProductName);
            txtCartProductPrice = itemView.findViewById(R.id.txtCartProductPrice);
            txtCartQuantity = itemView.findViewById(R.id.txtCartQuantity);
            btnRemoveCartItem = itemView.findViewById(R.id.btnRemoveCartItem);
        }
    }
}
