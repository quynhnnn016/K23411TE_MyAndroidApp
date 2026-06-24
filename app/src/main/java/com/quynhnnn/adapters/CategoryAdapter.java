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
import com.quynhnnn.models.Category;

public class CategoryAdapter extends ArrayAdapter<Category> {

    private Activity context;
    private int resource;

    public CategoryAdapter(@NonNull Activity context, int resource) {
        super(context, resource);
        this.context = context;
        this.resource = resource;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View custom = inflater.inflate(resource, null);
        Category cate = getItem(position);
        TextView txtCategoryId = custom.findViewById(R.id.txtCategoryId);
        TextView txtCategoryName = custom.findViewById(R.id.txtCategoryName);
        TextView txtDescription = custom.findViewById(R.id.txtDescription);
        txtCategoryId.setText(cate.getCategoryId()+"");
        txtCategoryName.setText(cate.getCategoryName()+"");
        txtDescription.setText(cate.getDescription()+"");

        return custom;
    }
}
