package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.dals.CategoryDAO;
import com.quynhnnn.models.Category;

public class CategoryNewActivity extends AppCompatActivity {

    EditText edtCategoryId;
    EditText edtCategoryName;
    EditText edtCategoryDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_category_new);
        addViews();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addViews() {
        edtCategoryId = findViewById(R.id.editTextText);
        edtCategoryName = findViewById(R.id.editTextText2);
        edtCategoryDescription = findViewById(R.id.editTextTextMultiLine);
    }

    public void processSaveCategory(View view) {
        String categoryId = edtCategoryId.getText().toString().trim();
        String categoryName = edtCategoryName.getText().toString().trim();
        String description = edtCategoryDescription.getText().toString().trim();

        if (categoryId.isEmpty() || categoryName.isEmpty()) {
            Toast.makeText(this, "Please enter Category ID and Name!", Toast.LENGTH_SHORT).show();
            return;
        }

        Category category = new Category(categoryId, categoryName, description);
        long result = CategoryDAO.saveNewCategory(this, category);

        if (result > 0) {
            Toast.makeText(this, "Category saved successfully!", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        } else {
            Toast.makeText(this, "Failed to save category!", Toast.LENGTH_SHORT).show();
        }
    }

    public void processCancelCategory(View view) {
        setResult(RESULT_CANCELED);
        finish();
    }
}
