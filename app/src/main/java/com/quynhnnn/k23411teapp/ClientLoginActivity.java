package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.quynhnnn.models.Customer;

public class ClientLoginActivity extends AppCompatActivity {

    EditText edtPhone;
    Button btnVerify;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_login);

        edtPhone = findViewById(R.id.edtPhone);
        btnVerify = findViewById(R.id.btnVerify);

        btnVerify.setOnClickListener(v -> verifyPhone());
    }

    private void verifyPhone() {
        String phone = edtPhone.getText().toString().trim();
        if (phone.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show();
            return;
        }

        DatabaseReference customersRef = FirebaseDatabase.getInstance().getReference("customers");
        customersRef.orderByChild("phone").equalTo(phone).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    for (DataSnapshot customerSnap : snapshot.getChildren()) {
                        Customer customer = customerSnap.getValue(Customer.class);
                        if (customer != null) {
                            Toast.makeText(ClientLoginActivity.this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(ClientLoginActivity.this, ClientMainActivity.class);
                            intent.putExtra("CUSTOMER_ID", customer.getCustomerId());
                            startActivity(intent);
                            finish();
                            return;
                        }
                    }
                } else {
                    Toast.makeText(ClientLoginActivity.this, "Số điện thoại không tồn tại trong hệ thống!", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ClientLoginActivity.this, "Lỗi kết nối Firebase", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
