package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.models.Employee;

public class AddEmployeeActivity extends AppCompatActivity {

    EditText edtId, edtName, edtPhone;

    AutoCompleteTextView actBirthPlace;

    String[] listOfBirthPlace;
    ArrayAdapter<String> adapterBirthPlace;

    Button btnSave, btnCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_employee);
        addViews();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvents() {
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                processSaveEmployee();
            }
        });
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                finish();
            }
        });
    }

    private void processSaveEmployee() {
        Employee emp = new Employee();
        emp.setId(edtId.getText().toString());
        emp.setName(edtName.getText().toString());
        emp.setPhone(edtPhone.getText().toString());
        emp.setAddress(actBirthPlace.getText().toString());

        Intent intent = new Intent();
        intent.putExtra("K23411TE_EMPLOYEE", emp);
        setResult(888, intent);
        //bat buoc call finish --> Advanced Employee --> foreground lifetime
        finish();
    }


    private void addViews() {
        edtId = findViewById(R.id.edtId);
        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        actBirthPlace = findViewById(R.id.actBirthPlace);

        listOfBirthPlace = getResources().getStringArray(R.array.arr_province);

        adapterBirthPlace = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                listOfBirthPlace);
        adapterBirthPlace.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        actBirthPlace.setAdapter(adapterBirthPlace);
        actBirthPlace.setThreshold(1);

        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);
    }

    public void goBack(android.view.View view) {
        finish();
    }

    public void saveEmployee(android.view.View view) {
        processSaveEmployee();
    }

    public void cancelEmployee(android.view.View view) {
        finish();
    }
}