package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.models.UserAccount;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.quynhnnn.models.Customer;
import com.quynhnnn.models.DataWarehouse;

public class MainActivity extends AppCompatActivity {

    TextView txtWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        
        addView();
    }
    private void addView() {
        txtWelcome = findViewById(R.id.txtWelcome);
        //Step 1: get Intent from login
        Intent intent = getIntent();
        //Step 2: get data from Intent
        UserAccount  acc = (UserAccount) intent.getSerializableExtra("UserAccount");
        if(acc!=null)
        {
            txtWelcome.setText(acc.toString());
        }
    }

    public void say_hello(View view) {
        Toast.makeText(this,
                "Hello K23411TE",
                Toast.LENGTH_LONG).show();

    }

    public void exit_app(View view) {
        finish();
    }

    public void show_my_major(View view) {
        //String my_major="E-commerce!!!";
        String my_major=getString(R.string.str_my_major);
        Toast.makeText(this, my_major, Toast.LENGTH_LONG).show();
    }

    public void openCalculatorApp(View view) {
        Intent intent=new Intent(MainActivity.this, CalculatorActivity.class);
        startActivity(intent);
    }

    public void openOrderManagement(View view) {
        Intent intent=new Intent(MainActivity.this, OrderManagementActivity.class);
        startActivity(intent);

    }

    public void openCategoryManagement(View view) {
        Intent intent=new Intent(MainActivity.this, CategoryActivity.class);
        startActivity(intent);
    }

    public void openMyContactManagement(View view) {
        Intent intent = new Intent(MainActivity.this, MyContactActivity.class);
        startActivity(intent);
    }

    public void openSmsSpyware(View view) {
        Intent intent = new Intent(MainActivity.this, SMSSpywareActivity.class);
        startActivity(intent);
    }

    public void openMultiThreadObjectDemo(View view) {
        Intent intent = new Intent(MainActivity.this, MultiThreadObjectActivity.class);
        startActivity(intent);
    }

    public void openWeatherApp(View view) {
        Intent intent = new Intent(MainActivity.this, ProvinceActivity.class);
        startActivity(intent);
    }

    public void openFirebaseContactDemo(View view) {
        Intent intent = new Intent(MainActivity.this, FirebaseContactActivity.class);
        startActivity(intent);
    }

    public void openSalesStatistics(View view) {
        Intent intent = new Intent(MainActivity.this, SalesStatisticsActivity.class);
        startActivity(intent);
    }

    public void syncCustomersToFirebase(View view) {
        DatabaseReference customersRef = FirebaseDatabase.getInstance().getReference("customers");
        for (Customer c : DataWarehouse.getCustomers()) {
            customersRef.child(c.getCustomerId()).setValue(c);
        }
        Toast.makeText(this, "Đã đồng bộ khách hàng lên Firebase!", Toast.LENGTH_SHORT).show();
    }
}