package com.quynhnnn.k23411teapp;

import android.app.ComponentCaller;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.adapters.EmployeeAdapter;
import com.quynhnnn.adapters.EmployeeExpandableAdapter;
import com.quynhnnn.models.Department;
import com.quynhnnn.models.Employee;

import java.util.ArrayList;

public class EmployeeAdvancedMainActivity extends AppCompatActivity {

    ExpandableListView elvEmployee;
    ArrayList<Department> displayDepartments;
    EmployeeExpandableAdapter adapterExpandable;

    Spinner spDepartment;
    ArrayList<Department> listOfDepartment;
    ArrayAdapter<Department> adapterDepartment;
    ImageView imgAddEmployee, imgEditEmployee, imgDeleteEmployee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_employee_advanced_main);
        addViews();
        addEvents();
        sampleData();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
        spDepartment.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, android.view.View view, int i, long l) {
                Department selectedDepartment = (Department) adapterView.getItemAtPosition(i);
                if (selectedDepartment != null) {
                    displayDepartments.clear();
                    if (selectedDepartment.getDepartmentId().equals("all")) {
                        // Nếu chọn "All", hiển thị tất cả các phòng ban thực tế (Cấp 1)
                        for (Department d : listOfDepartment) {
                            if (!d.getDepartmentId().equals("all")) {
                                displayDepartments.add(d);
                            }
                        }
                    } else {
                        // Nếu chọn phòng cụ thể, chỉ hiển thị phòng đó (Phân cấp)
                        displayDepartments.add(selectedDepartment);
                    }
                    adapterExpandable.notifyDataSetChanged();
                    
                    // Mở rộng tất cả các group để thấy nhân viên ngay lập tức
                    for (int j = 0; j < displayDepartments.size(); j++) {
                        elvEmployee.expandGroup(j);
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });

        imgAddEmployee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(EmployeeAdvancedMainActivity.this, AddEmployeeActivity.class);
                //startActivity(intent);
                startActivityForResult(intent, 999);
                }
        });

        imgDeleteEmployee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Thực hiện hành động xóa nhân viên
                android.widget.Toast.makeText(EmployeeAdvancedMainActivity.this, "Tính năng Xóa đang được phát triển!", android.widget.Toast.LENGTH_SHORT).show();
            }
        });

        imgEditEmployee.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Thực hiện hành động sửa nhân viên
                android.widget.Toast.makeText(EmployeeAdvancedMainActivity.this, "Tính năng Sửa đang được phát triển!", android.widget.Toast.LENGTH_SHORT).show();
            }
        });
    }


    private void sampleData() {
        // 1. Tạo danh sách nhân viên mẫu
        Employee e1 = new Employee("e1", "Nguyễn Văn Tèo", "0981234567");
        Employee e2 = new Employee("e2", "Lê Tiến", "0987654321");
        Employee e3 = new Employee("e3", "Hoàng Như Quỳnh", "0783458302");
        Employee e4 = new Employee("e4", "Võ Thị Vân", "0981112222");

        // 2. Tạo các phòng ban và phân bổ nhân viên
        Department d1 = new Department("d1", getString(R.string.str_dept_accounting));
        d1.addEmployee(e1);
        d1.addEmployee(e4);

        Department d2 = new Department("d2", getString(R.string.str_dept_hr));
        d2.addEmployee(e2);

        Department d3 = new Department("d3", getString(R.string.str_dept_admin));
        d3.addEmployee(e3);

        // 3. Tạo mục "Tất cả" (All) cho Spinner
        Department allDept = new Department("all", getString(R.string.str_all));

        // 4. Cập nhật dữ liệu vào danh sách của Spinner
        listOfDepartment.clear();
        listOfDepartment.add(allDept);
        listOfDepartment.add(d1);
        listOfDepartment.add(d2);
        listOfDepartment.add(d3);
        
        adapterDepartment.notifyDataSetChanged();
        
        // Mặc định chọn "All"
        spDepartment.setSelection(0);
    }

    private void addViews() {
        elvEmployee = findViewById(R.id.lvEmployee);
        displayDepartments = new ArrayList<>();
        adapterExpandable = new EmployeeExpandableAdapter(this, displayDepartments);
        elvEmployee.setAdapter(adapterExpandable);

        spDepartment = findViewById(R.id.spDepartment);
        listOfDepartment = new ArrayList<>();
        adapterDepartment = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                listOfDepartment);
        adapterDepartment.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDepartment.setAdapter(adapterDepartment);

        imgAddEmployee = findViewById(R.id.imgAddEmployee);
        imgEditEmployee = findViewById(R.id.imgEditEmployee);
        imgDeleteEmployee = findViewById(R.id.imgDeleteEmployee);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data, @NonNull ComponentCaller caller) {
        super.onActivityResult(requestCode, resultCode, data, caller);
        if (requestCode == 999 && resultCode == 888)
        {
            if (data != null) {
                Employee emp = (Employee) data.getSerializableExtra("K23411TE_EMPLOYEE");
                if (emp != null) {
                    Department selectedDept = (Department) spDepartment.getSelectedItem();
                    if (selectedDept != null && selectedDept.getDepartmentId().equals("all")) {
                        // Nếu chọn Tất cả, đưa vào phòng Nhân sự (HR) mặc định
                        Department hrDept = listOfDepartment.get(2);
                        hrDept.addEmployee(emp);
                    } else if (selectedDept != null) {
                        // Nếu chọn phòng cụ thể, đưa vào phòng đó
                        selectedDept.addEmployee(emp);
                    }
                    adapterExpandable.notifyDataSetChanged();
                }
            }
        }
    }

    public void goBack(android.view.View view) {
        finish();
    }
}