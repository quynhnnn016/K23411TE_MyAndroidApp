package com.quynhnnn.k23411teapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.quynhnnn.adapters.CartAdapter;
import com.quynhnnn.models.CartItem;
import com.quynhnnn.models.CartManager;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class CartActivity extends AppCompatActivity {

    private String customerId;

    RecyclerView rvCartItems;
    TextView txtTotalPrice;
    Button btnCheckout;

    CartAdapter cartAdapter;
    ArrayList<CartItem> cartItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.rvCartItems), (v, insets) -> {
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
        rvCartItems = findViewById(R.id.rvCartItems);
        txtTotalPrice = findViewById(R.id.txtTotalPrice);
        btnCheckout = findViewById(R.id.btnCheckout);

        rvCartItems.setLayoutManager(new LinearLayoutManager(this));
    }

    private void loadData() {
        cartItems = CartManager.getInstance().getCartItems();
        cartAdapter = new CartAdapter(this, cartItems, new CartAdapter.OnCartItemChangeListener() {
            @Override
            public void onCartItemRemoved(CartItem item) {
                CartManager.getInstance().removeFromCart(item.getProduct());
                cartAdapter.setCartItems(CartManager.getInstance().getCartItems());
                updateTotalPrice();
            }
        });
        rvCartItems.setAdapter(cartAdapter);
        updateTotalPrice();
    }

    private void updateTotalPrice() {
        double total = CartManager.getInstance().getTotalPrice();
        DecimalFormat df = new DecimalFormat("#,### đ");
        txtTotalPrice.setText(df.format(total));
    }

    private void addEvent() {
        btnCheckout.setOnClickListener(v -> {
            if (cartItems.isEmpty()) {
                Toast.makeText(CartActivity.this, "Giỏ hàng trống", Toast.LENGTH_SHORT).show();
            } else {
                if (customerId == null || customerId.isEmpty()) {
                    Toast.makeText(CartActivity.this, "Vui lòng đăng nhập lại!", Toast.LENGTH_SHORT).show();
                    return;
                }

                com.google.firebase.database.DatabaseReference ordersRef = com.google.firebase.database.FirebaseDatabase.getInstance().getReference("orders");
                String orderId = ordersRef.push().getKey();

                com.quynhnnn.models.Order newOrder = new com.quynhnnn.models.Order();
                newOrder.setOrderId(orderId);
                newOrder.setCustomerId(customerId);
                newOrder.setOrderDate(new java.util.Date());

                java.util.ArrayList<com.quynhnnn.models.OrderDetail> details = new java.util.ArrayList<>();
                for (CartItem item : CartManager.getInstance().getCartItems()) {
                    com.quynhnnn.models.OrderDetail d = new com.quynhnnn.models.OrderDetail();
                    d.setOrderId(orderId);
                    d.setProductId(item.getProduct().getProductId());
                    d.setPrice(item.getProduct().getPrice());
                    d.setQuantity(item.getQuantity());
                    details.add(d);
                }

                java.util.HashMap<String, Object> orderMap = new java.util.HashMap<>();
                orderMap.put("order", newOrder);
                orderMap.put("details", details);

                ordersRef.child(orderId).setValue(orderMap).addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(CartActivity.this, "Thanh toán thành công!", Toast.LENGTH_SHORT).show();
                        CartManager.getInstance().clearCart();
                        finish();
                    } else {
                        Toast.makeText(CartActivity.this, "Có lỗi xảy ra", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}
