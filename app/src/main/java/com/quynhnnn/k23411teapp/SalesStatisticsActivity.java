package com.quynhnnn.k23411teapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.quynhnnn.models.Customer;
import com.quynhnnn.models.Order;
import com.quynhnnn.models.OrderDetail;

import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class SalesStatisticsActivity extends AppCompatActivity {

    TextView txtTopCustomerName, txtTopCustomerPhone, txtTopCustomerAddress, txtTopCustomerRevenue;
    TextView txtTopOrderId, txtTopOrderCustomer, txtTopOrderDate, txtTopOrderValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sales_statistics);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.textViewTitle), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        addView();
        fetchDataAndCalculateStatistics();
    }

    private void addView() {
        // Top Customer
        txtTopCustomerName = findViewById(R.id.txtTopCustomerName);
        txtTopCustomerPhone = findViewById(R.id.txtTopCustomerPhone);
        txtTopCustomerAddress = findViewById(R.id.txtTopCustomerAddress);
        txtTopCustomerRevenue = findViewById(R.id.txtTopCustomerRevenue);

        // Top Order
        txtTopOrderId = findViewById(R.id.txtTopOrderId);
        txtTopOrderCustomer = findViewById(R.id.txtTopOrderCustomer);
        txtTopOrderDate = findViewById(R.id.txtTopOrderDate);
        txtTopOrderValue = findViewById(R.id.txtTopOrderValue);
    }

    private void fetchDataAndCalculateStatistics() {
        DatabaseReference ordersRef = FirebaseDatabase.getInstance().getReference("orders");
        
        ordersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (!snapshot.exists()) {
                    txtTopCustomerName.setText("Chưa có dữ liệu");
                    txtTopOrderId.setText("Chưa có dữ liệu");
                    return;
                }

                HashMap<String, Double> customerRevenueMap = new HashMap<>();
                
                String topOrderId = null;
                double maxOrderValue = -1;
                String topOrderCustomerId = null;
                Date topOrderDate = null;

                for (DataSnapshot orderSnap : snapshot.getChildren()) {
                    Order order = orderSnap.child("order").getValue(Order.class);
                    if (order == null) continue;
                    
                    double orderTotal = 0;
                    DataSnapshot detailsSnap = orderSnap.child("details");
                    for (DataSnapshot detailSnap : detailsSnap.getChildren()) {
                        OrderDetail detail = detailSnap.getValue(OrderDetail.class);
                        if (detail != null) {
                            orderTotal += detail.getPrice() * detail.getQuantity();
                        }
                    }

                    String customerId = order.getCustomerId();
                    if (customerId != null) {
                        double currentTotal = customerRevenueMap.containsKey(customerId) ? customerRevenueMap.get(customerId) : 0.0;
                        customerRevenueMap.put(customerId, currentTotal + orderTotal);
                        
                        if (orderTotal > maxOrderValue) {
                            maxOrderValue = orderTotal;
                            topOrderId = order.getOrderId();
                            topOrderCustomerId = customerId;
                            topOrderDate = order.getOrderDate();
                        }
                    }
                }

                String topCustomerId = null;
                double maxRevenue = -1;
                for (Map.Entry<String, Double> entry : customerRevenueMap.entrySet()) {
                    if (entry.getValue() > maxRevenue) {
                        maxRevenue = entry.getValue();
                        topCustomerId = entry.getKey();
                    }
                }

                displayTopCustomer(topCustomerId, maxRevenue);
                displayTopOrder(topOrderId, topOrderCustomerId, topOrderDate, maxOrderValue);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(SalesStatisticsActivity.this, "Lỗi tải dữ liệu: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayTopCustomer(String customerId, double revenue) {
        if (customerId == null) {
            txtTopCustomerName.setText("Không tìm thấy khách hàng");
            return;
        }

        DatabaseReference customersRef = FirebaseDatabase.getInstance().getReference("customers");
        customersRef.child(customerId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Customer c = snapshot.getValue(Customer.class);
                if (c != null) {
                    txtTopCustomerName.setText(c.getCusName() != null ? c.getCusName() : "Khách hàng " + customerId);
                    txtTopCustomerPhone.setText("SĐT: " + (c.getPhone() != null ? c.getPhone() : "N/A"));
                    txtTopCustomerAddress.setText("Địa chỉ: " + (c.getAddress() != null ? c.getAddress() : "N/A"));
                } else {
                    txtTopCustomerName.setText("Khách hàng ID: " + customerId);
                }

                DecimalFormat df = new DecimalFormat("#,### đ");
                txtTopCustomerRevenue.setText(df.format(revenue));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    private void displayTopOrder(String orderId, String customerId, Date orderDate, double orderValue) {
        if (orderId == null) {
            txtTopOrderId.setText("Không có đơn hàng nào");
            return;
        }

        txtTopOrderId.setText("Mã Đơn: " + orderId);
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        if (orderDate != null) {
            txtTopOrderDate.setText("Ngày đặt: " + sdf.format(orderDate));
        }

        DecimalFormat df = new DecimalFormat("#,### đ");
        txtTopOrderValue.setText(df.format(orderValue));

        if (customerId != null) {
            DatabaseReference customersRef = FirebaseDatabase.getInstance().getReference("customers");
            customersRef.child(customerId).addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    Customer c = snapshot.getValue(Customer.class);
                    if (c != null) {
                        txtTopOrderCustomer.setText("Khách hàng: " + (c.getCusName() != null ? c.getCusName() : customerId));
                    } else {
                        txtTopOrderCustomer.setText("Khách hàng: " + customerId);
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {}
            });
        }
    }
}
