package com.quynhnnn.k23411teapp;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.google.android.material.button.MaterialButton;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.models.DataWarehouse;
import com.quynhnnn.models.Order;
import com.quynhnnn.adapters.OrderAdapter;
import com.quynhnnn.models.OrderStatus;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

public class OrderManagementActivity extends AppCompatActivity {
    TextView txtFromDate, txtToDate;
    ImageView img_calendar_from, img_calendar_to;
    MaterialButton btn_clear, btn_filter;
    ListView lvOrder;
    ArrayList<Order> orders;
    OrderAdapter orderadapter;
    SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
    Calendar calFromDate = Calendar.getInstance();
    Calendar calToDate = Calendar.getInstance();
    DatePickerDialog.OnDateSetListener fromDateSetListener;
    DatePickerDialog.OnDateSetListener toDateSetListener;
    OrderStatus currentStatus = OrderStatus.All;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_order_management);
        addViews();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
        fromDateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(android.widget.DatePicker view, int i, int i1, int i2) {
                calFromDate.set(Calendar.YEAR, i);
                calFromDate.set(Calendar.MONTH, i1);
                calFromDate.set(Calendar.DAY_OF_MONTH, i2);
                txtFromDate.setText(sdf.format(calFromDate.getTime()));
            }
        };
        toDateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(android.widget.DatePicker view, int i, int i1, int i2) {
                calToDate.set(Calendar.YEAR, i);
                calToDate.set(Calendar.MONTH, i1);
                calToDate.set(Calendar.DAY_OF_MONTH, i2);
                txtToDate.setText(sdf.format(calToDate.getTime()));
            }
        };
        img_calendar_from.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog picker = new DatePickerDialog(
                        OrderManagementActivity.this,
                        fromDateSetListener,
                        calFromDate.get(Calendar.YEAR),
                        calFromDate.get(Calendar.MONTH),
                        calFromDate.get(Calendar.DAY_OF_MONTH)
                );
                picker.show();
            }
        });
        img_calendar_to.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog picker = new DatePickerDialog(
                        OrderManagementActivity.this,
                        toDateSetListener,
                        calToDate.get(Calendar.YEAR),
                        calToDate.get(Calendar.MONTH),
                        calToDate.get(Calendar.DAY_OF_MONTH)
                );
                picker.show();
            }
        });
        btn_clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentStatus = OrderStatus.All;
                orderadapter.clear();
                orderadapter.addAll(DataWarehouse.getOrders());
                orderadapter.notifyDataSetChanged();
            }
        });
        btn_filter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                applyFilters();
            }
        });
        
        lvOrder.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(android.widget.AdapterView<?> parent, View view, int position, long id) {
                Order order = orderadapter.getItem(position);
                if (order != null) {
                    double total = DataWarehouse.sumOfMoneyForOrder(order);
                    java.text.NumberFormat nf = java.text.NumberFormat.getCurrencyInstance(new java.util.Locale("vi", "VN"));
                    String message = "Mã ĐH: " + order.getOrderId() + "\n"
                            + "Ngày đặt: " + (order.getOrderDate() != null ? sdf.format(order.getOrderDate()) : "N/A") + "\n"
                            + "Trạng thái: " + (order.getOrderStatus() != null ? order.getOrderStatus().name() : "N/A") + "\n"
                            + "Mã Khách hàng: " + order.getCustomerId() + "\n"
                            + "Mã Nhân viên: " + order.getEmployeeId() + "\n"
                            + "Tổng tiền: " + nf.format(total);
                    
                    new android.app.AlertDialog.Builder(OrderManagementActivity.this)
                            .setTitle("Order Header Info")
                            .setMessage(message)
                            .setPositiveButton("Đóng", null)
                            .show();
                }
            }
        });
    }

    private void applyFilters() {
        String from = txtFromDate.getText().toString();
        String to = txtToDate.getText().toString();
        
        // Filter by date first
        ArrayList<Order> filteredByDate = DataWarehouse.filterOrders(from, to);
        
        // Then filter by status
        ArrayList<Order> finalFiltered = new ArrayList<>();
        if (currentStatus == OrderStatus.All) {
            finalFiltered.addAll(filteredByDate);
        } else {
            for (Order o : filteredByDate) {
                if (o.getOrderStatus() == currentStatus) {
                    finalFiltered.add(o);
                }
            }
        }
        
        orderadapter.clear();
        orderadapter.addAll(finalFiltered);
        orderadapter.notifyDataSetChanged();
    }

    private void addViews() {
        // Ánh xạ id textView12 và textView14 là nơi hiển thị giá trị ngày tháng
        txtFromDate = findViewById(R.id.textView12);
        txtToDate = findViewById(R.id.textView14);
        img_calendar_from = findViewById(R.id.img_calendar_from);
        img_calendar_to = findViewById(R.id.img_calendar_to);
        btn_clear = findViewById(R.id.btn_clear);
        btn_filter = findViewById(R.id.btn_filter);
        lvOrder = findViewById(R.id.lvOrder);
        
        orders = DataWarehouse.getOrders();
        orderadapter = new OrderAdapter(this, R.layout.order_customer_item, orders);
        lvOrder.setAdapter(orderadapter);
        
        // Thiết lập text mặc định ban đầu
        txtFromDate.setText(sdf.format(calFromDate.getTime()));
        txtToDate.setText(sdf.format(calToDate.getTime()));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.order_menu_status, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId()==R.id.mnu_order_status_all)
        {
            currentStatus = OrderStatus.All;
        }
        else if(item.getItemId()==R.id.mnu_order_status_completed)
        {
            currentStatus = OrderStatus.Completed;
        }
        else if(item.getItemId()==R.id.mnu_order_status_not_payment)
        {
            currentStatus = OrderStatus.NotPayment;
        }
        else if(item.getItemId()==R.id.mnu_order_status_on_logistic)
        {
            currentStatus = OrderStatus.OnLogistic;
        }
        else if(item.getItemId()==R.id.mnu_order_status_complait)
        {
            currentStatus = OrderStatus.Complait;
        }
        
        // Apply both date and status filters
        applyFilters();
        
        return super.onOptionsItemSelected(item);
    }
}