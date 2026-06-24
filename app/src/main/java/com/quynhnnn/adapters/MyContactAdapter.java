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
import com.quynhnnn.models.MyContact;

public class MyContactAdapter extends ArrayAdapter<MyContact> {

    private Activity context;
    private int resource;

    // Mảng màu cho avatar - mỗi contact sẽ có màu khác nhau
    private final int[] avatarColors = {
            0xFF1E88E5, // Blue
            0xFF43A047, // Green
            0xFFE53935, // Red
            0xFF8E24AA, // Purple
            0xFFFF8F00, // Amber
            0xFF00ACC1, // Cyan
            0xFFD81B60, // Pink
            0xFF3949AB, // Indigo
    };

    public MyContactAdapter(@NonNull Activity context, int resource) {
        super(context, resource);
        this.context = context;
        this.resource = resource;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View custom = inflater.inflate(resource, null);

        MyContact contact = getItem(position);

        TextView txtAvatar = custom.findViewById(R.id.txtAvatar);
        TextView txtContactName = custom.findViewById(R.id.txtContactName);
        TextView txtContactPhone = custom.findViewById(R.id.txtContactPhone);

        if (contact != null) {
            // Hiển thị chữ cái đầu tiên trong avatar
            String name = contact.getName();
            if (name != null && !name.isEmpty()) {
                txtAvatar.setText(String.valueOf(name.charAt(0)).toUpperCase());
            } else {
                txtAvatar.setText("?");
            }

            // Đổi màu avatar theo position
            int colorIndex = position % avatarColors.length;
            txtAvatar.getBackground().setTint(avatarColors[colorIndex]);

            txtContactName.setText(name != null ? name : "Unknown");
            txtContactPhone.setText(contact.getPhone() != null ? contact.getPhone() : "No phone");
        }

        return custom;
    }
}
