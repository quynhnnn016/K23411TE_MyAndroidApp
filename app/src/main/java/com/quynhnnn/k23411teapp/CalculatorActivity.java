package com.quynhnnn.k23411teapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatorActivity extends AppCompatActivity {
    EditText edtFormular;
    Button btnDel, btnCalculate;
    TextView txtMC, txtMR, txtMPlus, txtMMinus, txtMS, txtM;
    View.OnClickListener m_click_listener;
    String name_share_ref = "CalculatorState";
    String key_formular = "last_formular";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculator);
        addView();
        addEvents();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addView() {
        edtFormular=findViewById(R.id.edtFormular);
        btnDel=findViewById(R.id.btnDel);
        btnCalculate=findViewById(R.id.btnCalculate);
        txtMC=findViewById(R.id.txtMC);
        txtMR=findViewById(R.id.txtMR);
        txtMPlus=findViewById(R.id.txtMPlus);
        txtMMinus=findViewById(R.id.txtMMinus);
        txtMS=findViewById(R.id.txtMS);
        txtM=findViewById(R.id.txtM);
    }

    private void addEvents() {
        btnDel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String formular=edtFormular.getText().toString();
                String new_formular="";
                if (formular.length() > 1) {
                    new_formular = formular.substring(0, formular.length() - 1);
                }
                edtFormular.setText(new_formular);
            }
        });
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //Step 1:
                String formular=edtFormular.getText().toString();
                //Step 2:
                String result="";
                //result=eval(formular);
                //Step 3:
                edtFormular.setText(result);
            }
        });

        m_click_listener=new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(view.equals(txtM))
                {
                    Toast.makeText(CalculatorActivity.this,
                            "You clicked M", Toast.LENGTH_LONG).show();
                }
                else if(view.equals(txtMR))
                {
                    Toast.makeText(CalculatorActivity.this,
                            "You clicked MR", Toast.LENGTH_LONG).show();
                    //clicked MR
                }//do not use == to compare
                else if(view.equals(txtMC))
                {
                    Toast.makeText(CalculatorActivity.this,
                            "You clicked MC", Toast.LENGTH_LONG).show();
                }
            }
        };
        txtMC.setOnClickListener(m_click_listener);
        txtMR.setOnClickListener(m_click_listener);
        txtMPlus.setOnClickListener(m_click_listener);
        txtMMinus.setOnClickListener(m_click_listener);
        txtMS.setOnClickListener(m_click_listener);
        txtM.setOnClickListener(m_click_listener);
    }

    public void processInputData(View view) {
        Button btn = (Button) view;
        String new_value = btn.getText().toString();
        String current_value=edtFormular.getText().toString();
        String lasted_value=current_value+new_value;
        edtFormular.setText(lasted_value);
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Lưu trạng thái khi người dùng thoát hoặc chuyển app
        android.content.SharedPreferences preferences = getSharedPreferences(name_share_ref, MODE_PRIVATE);
        android.content.SharedPreferences.Editor editor = preferences.edit();
        editor.putString(key_formular, edtFormular.getText().toString());
        editor.apply();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Khôi phục lại trạng thái cũ khi quay lại app
        android.content.SharedPreferences preferences = getSharedPreferences(name_share_ref, MODE_PRIVATE);
        String lastFormular = preferences.getString(key_formular, "");
        edtFormular.setText(lastFormular);
        // Đưa con trỏ xuống cuối văn bản
        if (lastFormular.length() > 0) {
            edtFormular.setSelection(lastFormular.length());
        }
    }
}

