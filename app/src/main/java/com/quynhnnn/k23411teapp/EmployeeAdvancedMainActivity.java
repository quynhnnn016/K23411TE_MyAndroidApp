package com.quynhnnn.k23411teapp;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.adapters.EmployeeAdapter;
import com.quynhnnn.models.Employee;

import java.util.ArrayList;

public class EmployeeAdvancedMainActivity extends AppCompatActivity {

    ListView lvEmployee;
    ArrayList<Employee> listOfEmployee;
    EmployeeAdapter adapterEmployee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_employee_advanced_main);
        addViews();
        sampleData();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void sampleData() {
        listOfEmployee.add(new Employee("e1", "Tèo", "0981234567"));
        listOfEmployee.add(new Employee("e2", "Tiến", "0987654321"));
        listOfEmployee.add(new Employee("e3", "Quỳnh", "0783458302"));
        adapterEmployee.addAll(listOfEmployee);
        adapterEmployee.notifyDataSetChanged();
    }

    private void addViews() {
        lvEmployee = findViewById(R.id.lvEmployee);
        listOfEmployee = new ArrayList<>();
        adapterEmployee = new EmployeeAdapter(this, R.layout.item_custom_employee);
        lvEmployee.setAdapter(adapterEmployee);

    }

    public void goBack(android.view.View view) {
        finish();
    }
}