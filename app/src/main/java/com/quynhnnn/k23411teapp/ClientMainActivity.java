package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.quynhnnn.adapters.CategoryClientAdapter;
import com.quynhnnn.adapters.ProductClientAdapter;
import com.quynhnnn.models.Category;
import com.quynhnnn.models.DataWarehouse;
import com.quynhnnn.models.Product;

import java.util.ArrayList;

public class ClientMainActivity extends AppCompatActivity {

    private String customerId;

    RecyclerView rvCategories;
    RecyclerView rvProducts;
    FloatingActionButton fabCart;

    ArrayList<Category> categories;
    ArrayList<Product> allProducts;
    
    CategoryClientAdapter categoryAdapter;
    ProductClientAdapter productAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_client_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.rvCategories), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        customerId = getIntent().getStringExtra("CUSTOMER_ID");

        addView();
        loadData();
        addEvent();
    }

    private void addView() {
        rvCategories = findViewById(R.id.rvCategories);
        rvProducts = findViewById(R.id.rvProducts);
        fabCart = findViewById(R.id.fabCart);
        
        rvCategories.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        rvProducts.setLayoutManager(new GridLayoutManager(this, 2));
    }

    private void loadData() {
        categories = new ArrayList<>();
        // Add "All" category for filtering
        categories.add(new Category("all", "Tất cả", "Tất cả sản phẩm"));
        categories.addAll(DataWarehouse.getCategories());

        allProducts = DataWarehouse.getProducts();

        categoryAdapter = new CategoryClientAdapter(this, categories, new CategoryClientAdapter.OnCategoryClickListener() {
            @Override
            public void onCategoryClick(Category category) {
                filterProducts(category);
            }
        });
        rvCategories.setAdapter(categoryAdapter);

        productAdapter = new ProductClientAdapter(this, allProducts);
        rvProducts.setAdapter(productAdapter);
    }
    
    private void filterProducts(Category category) {
        if (category.getCategoryId().equals("all")) {
            productAdapter.setProducts(allProducts);
        } else {
            ArrayList<Product> filteredList = new ArrayList<>();
            for (Product p : allProducts) {
                if (p.getCateId() != null && p.getCateId().equals(category.getCategoryId())) {
                    filteredList.add(p);
                }
            }
            productAdapter.setProducts(filteredList);
        }
    }

    private void addEvent() {
        fabCart.setOnClickListener(v -> {
            Intent intent = new Intent(ClientMainActivity.this, CartActivity.class);
            intent.putExtra("CUSTOMER_ID", customerId);
            startActivity(intent);
        });
    }
}
