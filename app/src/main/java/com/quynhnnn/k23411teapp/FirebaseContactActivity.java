package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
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
import com.quynhnnn.models.MyContact;

public class FirebaseContactActivity extends AppCompatActivity {

    ListView lvContact;
    ArrayAdapter<MyContact> contactAdapter;
    private static final String TAG = "FIREBASE";
    
    DatabaseReference myRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_firebase_contact);
        
        addViews();
        addEvents();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addViews() {
        lvContact = findViewById(R.id.lvContact);
        contactAdapter = new com.quynhnnn.adapters.FirebaseContactAdapter(this, R.layout.item_firebase_contact);
        lvContact.setAdapter(contactAdapter);
        
        loadData();
    }

    private void addEvents() {
        // Sự kiện chạm (Touch/Click) vào một dòng để xem chi tiết/Sửa/Xóa (Ảnh 3)
        lvContact.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                MyContact contact = contactAdapter.getItem(position);
                Intent intent = new Intent(FirebaseContactActivity.this, FirebaseContactDetailActivity.class);
                intent.putExtra("CONTACT", contact);
                startActivity(intent);
            }
        });
    }

    // Hàm cho nút "Insert Contact" trên giao diện
    public void openAddContact(View view) {
        Intent intent = new Intent(FirebaseContactActivity.this, FirebaseContactDetailActivity.class);
        startActivity(intent);
    }

    private void loadData() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        myRef = database.getReference("contacts");
        
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                contactAdapter.clear();
                Log.d(TAG, "Data changed, count: " + dataSnapshot.getChildrenCount());
                for (DataSnapshot data : dataSnapshot.getChildren()) {
                    try {
                        MyContact contact = data.getValue(MyContact.class);
                        if (contact != null) {
                            if (contact.getId() == null) contact.setId(data.getKey());
                            contactAdapter.add(contact);
                            Log.d(TAG, "Loaded contact: " + contact.getName());
                        }
                    } catch (Exception e) {
                        Log.e(TAG, "Error parsing contact: " + e.getMessage());
                        // Fallback an toàn, tránh crash nếu kiểu dữ liệu trên Firebase bị sai (ví dụ số nguyên thay vì chuỗi)
                        try {
                            String name = data.child("name").getValue() != null ? String.valueOf(data.child("name").getValue()) : "";
                            String phone = data.child("phone").getValue() != null ? String.valueOf(data.child("phone").getValue()) : "";
                            String email = data.child("email").getValue() != null ? String.valueOf(data.child("email").getValue()) : "";
                            String id = data.getKey();
                            contactAdapter.add(new MyContact(id, name, phone, email));
                        } catch (Exception ex2) {
                            Log.e(TAG, "Fallback parsing failed: " + ex2.getMessage());
                        }
                    }
                }
                contactAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.w(TAG, "loadPost:onCancelled", databaseError.toException());
                Toast.makeText(FirebaseContactActivity.this, "Không thể tải dữ liệu: " + databaseError.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
