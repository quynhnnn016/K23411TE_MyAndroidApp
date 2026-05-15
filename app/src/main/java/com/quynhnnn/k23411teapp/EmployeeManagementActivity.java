package com.quynhnnn.k23411teapp;

import android.app.Dialog;
import androidx.appcompat.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class EmployeeManagementActivity extends AppCompatActivity {
    EditText edtId, edtName, edtPhone;
    Button btnSave, btnDelete, btnExit;
    ListView lvEmployee;

    ArrayList<String> listOfEmployee;
    ArrayAdapter<String> adapterEmployee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_employee_management);
        
        addView();
        addEvents();
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void sampleData() {
        listOfEmployee.add("e1-Tèo-0981234567");
        listOfEmployee.add("e2-Tiến-0987654321");
        listOfEmployee.add("e3-Quỳnh-0912345678");
        
        Random random = new Random();
        for(int i = 4; i <= 20; i++) {
            String id="e"+i;
            String name="Employee "+i;
            String phone="090";
            int provider = random.nextInt(3);
            if (provider==1) phone="098";
            else if (provider==2) phone="094";
            for (int p=1; p<=7; p++)
                phone+=random.nextInt(10);
            listOfEmployee.add(id+"-"+name+"-"+phone);
        }
        adapterEmployee.notifyDataSetChanged();
    }

    private void addView() {
        edtId = findViewById(R.id.edtId);
        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);
        btnExit = findViewById(R.id.btnExit_1);
        lvEmployee = findViewById(R.id.lvEmployee);
        
        listOfEmployee = new ArrayList<>();
        adapterEmployee = new ArrayAdapter<>(this,
                R.layout.item_employee,
                listOfEmployee);
        lvEmployee.setAdapter(adapterEmployee);
        lvEmployee.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
    }

    @Override
    protected void onPause() {
        super.onPause();
        savePreferences();
    }

    @Override
    protected void onResume() {
        super.onResume();
        restorePreferences();
    }

    private void savePreferences() {
        SharedPreferences preferences = getSharedPreferences("EmployeePrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        
        // Lưu toàn bộ danh sách nhân viên thành chuỗi phân cách bởi ###
        StringBuilder sb = new StringBuilder();
        for (String emp : listOfEmployee) {
            sb.append(emp).append("###");
        }
        editor.putString("full_employee_list", sb.toString());
        
        int selectedPosition = lvEmployee.getCheckedItemPosition();
        editor.putInt("lastSelectedPosition", selectedPosition);
        editor.apply();
    }

    private void restorePreferences() {
        SharedPreferences preferences = getSharedPreferences("EmployeePrefs", MODE_PRIVATE);
        
        String savedData = preferences.getString("full_employee_list", "");
        if (!savedData.isEmpty()) {
            listOfEmployee.clear();
            String[] items = savedData.split("###");
            for (String item : items) {
                if (!item.trim().isEmpty()) listOfEmployee.add(item);
            }
            adapterEmployee.notifyDataSetChanged();
        } else if (listOfEmployee.isEmpty()) {
            sampleData();
        }

        int lastPosition = preferences.getInt("lastSelectedPosition", -1);
        if (lastPosition != -1 && lastPosition < listOfEmployee.size()) {
            lvEmployee.setItemChecked(lastPosition, true);
            lvEmployee.setSelection(lastPosition);
            
            String item = listOfEmployee.get(lastPosition);
            String[] arrInfor = item.split("-");
            if (arrInfor.length >= 3) {
                edtId.setText(arrInfor[0]);
                edtName.setText(arrInfor[1]);
                edtPhone.setText(arrInfor[2]);
            }
        }
    }

    private void addEvents() {
        lvEmployee.setOnItemClickListener((parent, view, position, id) -> {
            String item = listOfEmployee.get(position);
            String[] arrInfor = item.split("-");
            if (arrInfor.length >= 3) {
                edtId.setText(arrInfor[0]);
                edtName.setText(arrInfor[1]);
                edtPhone.setText(arrInfor[2]);
                edtId.requestFocus();
            }
        });

        if (btnExit != null) {
            btnExit.setOnClickListener(v -> closeActivity(v));
        }

        if (btnSave != null) {
            btnSave.setOnClickListener(this::saveEmployee);
        }

        if (btnDelete != null) {
            btnDelete.setOnClickListener(this::deleteEmployee);
        }
    }

    public void closeActivity(View view) {
        Dialog dialog = new Dialog(EmployeeManagementActivity.this);
        dialog.setContentView(R.layout.custom_dialog);
        dialog.setCanceledOnTouchOutside(false);
        
        ImageView imgYes = dialog.findViewById(R.id.ImgYes);
        ImageView imgCancel = dialog.findViewById(R.id.ImgCancel);
        
        imgYes.setOnClickListener(v -> finish());
        imgCancel.setOnClickListener(v -> dialog.dismiss());
        
        dialog.show();
    }

    public void saveEmployee(View view) {
        String id = edtId.getText().toString().trim();
        String name = edtName.getText().toString().trim();
        String phone = edtPhone.getText().toString().trim();

        if (id.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, getString(R.string.msg_input_id_name), Toast.LENGTH_SHORT).show();
            return;
        }

        String newEmpData = id + "-" + name + "-" + phone;
        int foundIndex = -1;

        // 1. Lọc dựa trên ID (Filter based on ID)
        for (int i = 0; i < listOfEmployee.size(); i++) {
            String currentItem = listOfEmployee.get(i);
            String[] parts = currentItem.split("-");
            if (parts.length > 0 && parts[0].equalsIgnoreCase(id)) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {
            // 2. Nếu đã tồn tại -> Cập nhật (Modify)
            listOfEmployee.set(foundIndex, newEmpData);
            Toast.makeText(this, getString(R.string.msg_updated_employee, id), Toast.LENGTH_SHORT).show();
        } else {
            // 3. Nếu chưa tồn tại -> Thêm mới (Create a new line)
            listOfEmployee.add(0, newEmpData);
            foundIndex = 0;
            Toast.makeText(this, getString(R.string.msg_added_employee), Toast.LENGTH_SHORT).show();
        }

        adapterEmployee.notifyDataSetChanged();
        lvEmployee.setItemChecked(foundIndex, true);
        lvEmployee.setSelection(foundIndex);
        savePreferences();
    }

    public void deleteEmployee(View view) {
        int pos = lvEmployee.getCheckedItemPosition();
        if (pos == ListView.INVALID_POSITION || pos >= listOfEmployee.size()) {
            Toast.makeText(this, getString(R.string.msg_select_to_delete), Toast.LENGTH_SHORT).show();
            return;
        }

        String item = listOfEmployee.get(pos);
        String id = item.split("-")[0];

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.msg_confirm_delete_title));
        builder.setMessage(getString(R.string.msg_confirm_delete_content, id));
        builder.setIcon(android.R.drawable.ic_delete);

        builder.setPositiveButton(getString(R.string.str_yes), (dialog, which) -> {
            listOfEmployee.remove(pos);
            adapterEmployee.notifyDataSetChanged();

            // Xóa trắng input và bỏ chọn
            edtId.setText("");
            edtName.setText("");
            edtPhone.setText("");
            lvEmployee.setItemChecked(pos, false);

            savePreferences();
            Toast.makeText(this, getString(R.string.msg_deleted_success, id), Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton(getString(R.string.str_no), (dialog, which) -> dialog.dismiss());

        builder.create().show();
    }
}
