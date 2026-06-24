package com.quynhnnn.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.quynhnnn.k23411teapp.R;
import com.quynhnnn.models.DataWarehouse;
import com.quynhnnn.models.Order;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class OrderAdapter extends ArrayAdapter<Order> {

    private Context context;
    private int resource;
    private List<Order> objects;
    private SimpleDateFormat sdf;
    private NumberFormat nf;

    public OrderAdapter(@NonNull Context context, int resource, @NonNull List<Order> objects) {
        super(context, resource, objects);
        this.context = context;
        this.resource = resource;
        this.objects = objects;
        
        sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        nf = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(resource, parent, false);
        }

        Order order = objects.get(position);
        if (order != null) {
            TextView tvOrderId = convertView.findViewById(R.id.orderId);
            TextView tvOrderDate = convertView.findViewById(R.id.orderDate);
            TextView tvOrderStatus = convertView.findViewById(R.id.orderStatus);
            TextView tvTotalAmount = convertView.findViewById(R.id.sumOfMoney);

            if (tvOrderId != null) {
                tvOrderId.setText("Order #" + order.getOrderId());
            }
            
            if (tvOrderDate != null) {
                if (order.getOrderDate() != null) {
                    tvOrderDate.setText(sdf.format(order.getOrderDate()));
                } else {
                    tvOrderDate.setText("");
                }
            }
            
            if (tvOrderStatus != null) {
                if (order.getOrderStatus() != null) {
                    tvOrderStatus.setText(order.getOrderStatus().name().toUpperCase());
                    switch (order.getOrderStatus()) {
                        case Completed: 
                            tvOrderStatus.setTextColor(android.graphics.Color.parseColor("#4CAF50")); // Green
                            break;
                        case NotPayment: 
                            tvOrderStatus.setTextColor(android.graphics.Color.parseColor("#F44336")); // Red
                            break;
                        case OnLogistic: 
                            tvOrderStatus.setTextColor(android.graphics.Color.parseColor("#FF9800")); // Orange
                            break;
                        case Complait: 
                            tvOrderStatus.setTextColor(android.graphics.Color.parseColor("#9C27B0")); // Purple
                            break;
                        default: 
                            tvOrderStatus.setTextColor(android.graphics.Color.parseColor("#757575"));
                    }
                } else {
                    tvOrderStatus.setText("N/A");
                    tvOrderStatus.setTextColor(android.graphics.Color.parseColor("#757575"));
                }
            }

            if (tvTotalAmount != null) {
                double total = DataWarehouse.sumOfMoneyForOrder(order);
                tvTotalAmount.setText(nf.format(total));
            }
        }

        return convertView;
    }
}

