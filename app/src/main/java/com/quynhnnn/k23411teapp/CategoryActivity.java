package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.AdapterView;
import android.widget.ListView;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.adapters.CategoryAdapter;
import com.quynhnnn.dals.CategoryDAO;
import com.quynhnnn.models.Category;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {

    ListView lvCategory;
    ArrayList<Category> categories;
    CategoryAdapter categoryAdapter;
    CategoryDAO categoryDAO = new CategoryDAO();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_category);
        addViews();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
        lvCategory.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int i, long id) {
                Category selectedCategory = categories.get(i);
                new AlertDialog.Builder(CategoryActivity.this)
                        .setTitle("Delete Category")
                        .setMessage("Are you sure you want to delete \"" + selectedCategory.getCategoryName() + "\"?")
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .setPositiveButton("Yes", (dialog, which) -> {
                            long result = CategoryDAO.removeCategory(CategoryActivity.this, selectedCategory.getCategoryId());
                            if (result > 0) {
                                categories.remove(i);
                                categoryAdapter.clear();
                                categoryAdapter.addAll(categories);
                                categoryAdapter.notifyDataSetChanged();
                                Toast.makeText(CategoryActivity.this, "Category deleted!", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(CategoryActivity.this, "Failed to delete category!", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .setNegativeButton("No", (dialog, which) -> dialog.cancel())
                        .show();
                return true;
            }
        });
    }

    private void addViews() {
        lvCategory = findViewById(R.id.lvCategory);
        categories = categoryDAO.getCategories(this);
        categoryAdapter = new CategoryAdapter(this, R.layout.category_custom_item);
        categoryAdapter.addAll(categories);
        lvCategory.setAdapter(categoryAdapter);

        // Xử lý sự kiện click vào danh mục -> chuyển sang màn hình sản phẩm
        lvCategory.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Category selectedCategory = categoryAdapter.getItem(position);
                Intent intent = new Intent(CategoryActivity.this, ProductActivity.class);
                // Truyền dữ liệu qua Adapter (Intent)
                intent.putExtra("categoryId", selectedCategory.getCategoryId());
                intent.putExtra("categoryName", selectedCategory.getCategoryName());
                startActivity(intent);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.category_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.mnu_category_new)
        {
            Intent intent = new Intent(this, CategoryNewActivity.class);
            startActivityForResult(intent, 1);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 1 && resultCode == RESULT_OK)
        {
            categories = categoryDAO.getCategories(this);
            categoryAdapter.clear();
            categoryAdapter.addAll(categories);
            categoryAdapter.notifyDataSetChanged();
        }
    }
}