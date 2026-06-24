package com.quynhnnn.adapters;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.quynhnnn.k23411teapp.R;
import com.quynhnnn.models.MyContact;

import java.util.List;
import java.util.Random;

public class FirebaseContactAdapter extends ArrayAdapter<MyContact> {
    private Context context;
    private int resource;

    public FirebaseContactAdapter(@NonNull Context context, int resource) {
        super(context, resource);
        this.context = context;
        this.resource = resource;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(resource, parent, false);
        }

        MyContact contact = getItem(position);
        if (contact != null) {
            TextView txtName = view.findViewById(R.id.txtName);
            TextView txtPhone = view.findViewById(R.id.txtPhone);
            TextView txtEmail = view.findViewById(R.id.txtEmail);
            TextView txtAvatarInitial = view.findViewById(R.id.txtAvatarInitial);
            FrameLayout avatarFrame = (FrameLayout) txtAvatarInitial.getParent();

            txtName.setText(contact.getName() != null && !contact.getName().isEmpty() ? contact.getName() : "Unknown");
            txtPhone.setText(contact.getPhone() != null && !contact.getPhone().isEmpty() ? contact.getPhone() : "No Phone");
            txtEmail.setText(contact.getEmail() != null && !contact.getEmail().isEmpty() ? contact.getEmail() : "No Email");

            // Set Avatar Initial
            String firstLetter = "U";
            if (contact.getName() != null && !contact.getName().trim().isEmpty()) {
                firstLetter = contact.getName().trim().substring(0, 1).toUpperCase();
            }
            txtAvatarInitial.setText(firstLetter);

            // Set Avatar background color randomly for a nice look
            GradientDrawable shape = new GradientDrawable();
            shape.setShape(GradientDrawable.OVAL);
            shape.setColor(getRandomColor());
            avatarFrame.setBackground(shape);
        }

        return view;
    }

    private int getRandomColor() {
        String[] colors = {"#F44336", "#E91E63", "#9C27B0", "#673AB7", "#3F51B5", "#2196F3", "#03A9F4", "#00BCD4", "#009688", "#4CAF50", "#FF9800", "#FF5722"};
        int random = new Random().nextInt(colors.length);
        return Color.parseColor(colors[random]);
    }
}
