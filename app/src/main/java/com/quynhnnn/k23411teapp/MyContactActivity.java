package com.quynhnnn.k23411teapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.adapters.MyContactAdapter;
import com.quynhnnn.dals.MyContactDAO;
import com.quynhnnn.models.MyContact;

import java.util.ArrayList;

public class MyContactActivity extends AppCompatActivity {

    private static final int REQUEST_READ_CONTACTS = 100;

    ListView lvMyContact;
    TextView txtContactCount;
    ArrayList<MyContact> contacts;
    MyContactAdapter adapterMyContact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_contact);

        lvMyContact = findViewById(R.id.lvMyContact);
        txtContactCount = findViewById(R.id.txtContactCount);

        // Kiểm tra quyền runtime trước khi đọc contacts
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS)
                == PackageManager.PERMISSION_GRANTED) {
            addViews();
            addEvents();
        } else {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.READ_CONTACTS},
                    REQUEST_READ_CONTACTS);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_READ_CONTACTS) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                addViews();
                addEvents();
            } else {
                Toast.makeText(this, "Permission denied! Cannot read contacts.",
                        Toast.LENGTH_LONG).show();
                txtContactCount.setText("Permission denied");
            }
        }
    }

    private void addEvents() {
        lvMyContact.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int i, long l) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + contacts.get(i).getPhone()));
                startActivity(intent);
            }
        });
    }

    private void addViews() {
        contacts = MyContactDAO.getMyContacts(this);
        adapterMyContact = new MyContactAdapter(this, R.layout.contact_custom_item);
        adapterMyContact.addAll(contacts);
        lvMyContact.setAdapter(adapterMyContact);

        // Cập nhật số lượng contacts trong header
        txtContactCount.setText(contacts.size() + " contacts found");
    }
}