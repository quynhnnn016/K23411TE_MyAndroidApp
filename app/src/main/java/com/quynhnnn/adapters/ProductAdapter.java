package com.quynhnnn.adapters;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.quynhnnn.k23411teapp.R;
import com.quynhnnn.models.Product;

import java.text.NumberFormat;
import java.util.Locale;

public class ProductAdapter extends ArrayAdapter<Product> {

    private Activity context;
    private int resource;

    public ProductAdapter(@NonNull Activity context, int resource) {
        super(context, resource);
        this.context = context;
        this.resource = resource;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View custom = inflater.inflate(resource, null);

        Product product = getItem(position);

        TextView txtProductId   = custom.findViewById(R.id.txtProductId);
        TextView txtProductName = custom.findViewById(R.id.txtProductName);
        TextView txtPrice       = custom.findViewById(R.id.txtPrice);
        TextView txtQuantity    = custom.findViewById(R.id.txtQuantity);

        txtProductId.setText(product.getProductId());
        txtProductName.setText(product.getProductName());

        // Định dạng giá tiền theo VND
        NumberFormat formatter = NumberFormat.getNumberInstance(new Locale("vi", "VN"));
        txtPrice.setText("Giá: " + formatter.format(product.getPrice()) + "đ");
        txtQuantity.setText("SL: " + product.getQuantity());

        return custom;
    }
}
