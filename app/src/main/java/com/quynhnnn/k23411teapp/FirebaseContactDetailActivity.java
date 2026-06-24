package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.quynhnnn.models.MyContact;

public class FirebaseContactDetailActivity extends AppCompatActivity {

    EditText edtId, edtName, edtPhone, edtEmail;
    Button btnSave, btnUpdate, btnDelete;
    
    DatabaseReference myRef;
    MyContact selectedContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_firebase_contact_detail);

        myRef = FirebaseDatabase.getInstance().getReference("contacts");
        addViews();
        
        // Kiểm tra xem là chế độ Thêm mới hay Chỉnh sửa
        Intent intent = getIntent();
        selectedContact = (MyContact) intent.getSerializableExtra("CONTACT");
        
        if (selectedContact != null) {
            // Chế độ Chỉnh sửa/Xóa
            edtId.setText(selectedContact.getId());
            edtId.setEnabled(false); // Không cho sửa ID/Key
            edtName.setText(selectedContact.getName());
            edtPhone.setText(selectedContact.getPhone());
            edtEmail.setText(selectedContact.getEmail());
            
            btnSave.setVisibility(View.GONE);
            btnUpdate.setVisibility(View.VISIBLE);
            btnDelete.setVisibility(View.VISIBLE);
        } else {
            // Chế độ Thêm mới
            btnSave.setVisibility(View.VISIBLE);
            btnUpdate.setVisibility(View.GONE);
            btnDelete.setVisibility(View.GONE);
        }
    }

    private void addViews() {
        edtId = findViewById(R.id.edtContactId);
        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtEmail = findViewById(R.id.edtEmail);
        btnSave = findViewById(R.id.btnSave);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
    }

    public void processInsertContact(View view) {
        try {
            String id = edtId.getText().toString().trim();
            String name = edtName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();

            if (id.isEmpty()) {
                // Tự động sinh ID duy nhất nếu người dùng không nhập ID
                id = myRef.push().getKey();
            }

            // Dùng đối tượng MyContact để gán giá trị lên Firebase dễ quản lý hơn
            MyContact contact = new MyContact(id, name, phone, email);
            myRef.child(id).setValue(contact);
            
            Toast.makeText(this, "Thêm thành công!", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception ex) {
            Toast.makeText(this, "Lỗi thêm mới: " + ex.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public void processUpdate(View view) {
        try {
            String id = edtId.getText().toString().trim();
            String name = edtName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            
            if (id.isEmpty()) {
                Toast.makeText(this, "Không tìm thấy ID liên hệ!", Toast.LENGTH_SHORT).show();
                return;
            }

            MyContact contact = new MyContact(id, name, phone, email);
            myRef.child(id).setValue(contact);
            
            Toast.makeText(this, "Cập nhật thành công!", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception ex) {
            Toast.makeText(this, "Lỗi cập nhật: " + ex.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public void processDelete(View view) {
        try {
            String id = edtId.getText().toString().trim();
            if (id.isEmpty()) {
                Toast.makeText(this, "Không tìm thấy ID liên hệ!", Toast.LENGTH_SHORT).show();
                return;
            }
            myRef.child(id).removeValue();
            
            Toast.makeText(this, "Đã xóa!", Toast.LENGTH_SHORT).show();
            finish();
        } catch (Exception ex) {
            Toast.makeText(this, "Lỗi xóa: " + ex.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    public void processBack(View view) {
        finish();
    }
}
