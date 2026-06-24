package com.quynhnnn.k23411teapp;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.adapters.ProductAdapter;
import com.quynhnnn.dals.ProductDAO;
import com.quynhnnn.models.Product;

import java.util.ArrayList;

public class ProductActivity extends AppCompatActivity {

    ListView lvProduct;
    ArrayList<Product> products;
    ProductAdapter productAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product);

        // Nhận dữ liệu được truyền từ CategoryActivity qua Intent (Adapter)
        String categoryId   = getIntent().getStringExtra("categoryId");
        String categoryName = getIntent().getStringExtra("categoryName");

        // Hiển thị tên danh mục lên thanh tiêu đề
        if (getSupportActionBar() != null && categoryName != null) {
            getSupportActionBar().setTitle("Sản phẩm: " + categoryName);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainProduct), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        addViews(categoryId);
    }

    private void addViews(String categoryId) {
        lvProduct = findViewById(R.id.lvProduct);

        // Lấy danh sách sản phẩm theo danh mục
        products = ProductDAO.getProductsByCategoryId(categoryId);

        // Tạo Adapter và nạp dữ liệu
        productAdapter = new ProductAdapter(this, R.layout.product_custom_item);
        productAdapter.addAll(products);
        lvProduct.setAdapter(productAdapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
