package com.quynhnnn.k23411teapp;

import static android.content.Context.MODE_PRIVATE;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    EditText edtUserName;
    EditText edtPassword;
    TextView txtMessage;

    CheckBox chkSaveInfor;

    String name_share_ref="LoginInfor";

    RadioButton radAdministrator, radEmployee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        addView();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addView() {
        edtUserName=findViewById(R.id.edtUserName);
        edtPassword=findViewById(R.id.edtPassword);
        txtMessage=findViewById(R.id.txtMessage);
        chkSaveInfor=findViewById(R.id.chkSaveInfor);
        radAdministrator=findViewById(R.id.radAdministrator);
        radEmployee=findViewById(R.id.radEmployee);
    }

    public void loginSystem(View view) {
        String username=edtUserName.getText().toString();
        String pwd=edtPassword.getText().toString();
        if(username.equalsIgnoreCase("admin") && pwd.equals("123"))
        {
            SharedPreferences preferences=getSharedPreferences(name_share_ref, MODE_PRIVATE);
            SharedPreferences.Editor editor=preferences.edit();
            editor.putString("Username", username);
            editor.putString("Password", pwd);
            boolean saved=chkSaveInfor.isChecked();
            editor.putBoolean("Saved", saved);
            editor.commit();
            // dĩ nhiên còn bước check quyền thực sự từ server gửi về khi đăng nhập thành công
            if(radAdministrator.isChecked()) {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
            }
            else
            {
                Intent intent = new Intent(LoginActivity.this, EmployeeAdvancedMainActivity.class);
                startActivity(intent);
            }
            txtMessage.setText(getString(R.string.str_login_successful));
        }
        else
        {
            txtMessage.setText(getString(R.string.str_login_failed));
        }
    }

    public void exitSystem(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder(LoginActivity.this);
        builder.setTitle(getString(R.string.str_confirm_exit_title));
        builder.setMessage(getString(R.string.str_confirm_exit_message));
        builder.setIcon(android.R.drawable.ic_dialog_alert);
        builder.setPositiveButton(getString(R.string.str_confirm_exit_yes), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {
                finish();
            }
        });
        builder.setNegativeButton(getString(R.string.str_confirm_exit_no), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {
                dialog.cancel();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        SharedPreferences preferences=getSharedPreferences(name_share_ref, MODE_PRIVATE);
        String username=preferences.getString("Username", "");
        String password=preferences.getString("Password", "");
        boolean saved=preferences.getBoolean("Saved", false);
        if(saved)
        {
            edtUserName.setText(username);
            edtPassword.setText(password);
        }
        chkSaveInfor.setChecked(saved);
    }
}