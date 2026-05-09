package com.quynhnnn.k23411teapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CalculatorActivity extends AppCompatActivity {
    EditText edtFormular;
    Button btnDel, btnCalculate;
    ImageButton btnBack;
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
        edtFormular = findViewById(R.id.edtFormular);
        btnDel = findViewById(R.id.btnDel);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnBack = findViewById(R.id.btnBack);

        // Khởi tạo thêm các nút xóa
        findViewById(R.id.btnC).setOnClickListener(v -> edtFormular.setText(""));
        findViewById(R.id.btnCE).setOnClickListener(v -> edtFormular.setText(""));
        
        // Xử lý nút dấu chấm thập phân
        findViewById(R.id.btnDot).setOnClickListener(v -> {
            String current = edtFormular.getText().toString();
            if (current.isEmpty()) {
                edtFormular.setText("0.");
            } else {
                // Kiểm tra xem số cuối cùng đã có dấu chấm chưa
                String[] parts = current.split("[\\+\\−\\×\\÷]");
                String lastPart = parts[parts.length - 1];
                if (!lastPart.contains(".")) {
                    edtFormular.setText(current + ".");
                }
            }
            edtFormular.setSelection(edtFormular.getText().length());
        });

        txtMC = findViewById(R.id.txtMC);
        txtMR = findViewById(R.id.txtMR);
        txtMPlus = findViewById(R.id.txtMPlus);
        txtMMinus = findViewById(R.id.txtMMinus);
        txtMS = findViewById(R.id.txtMS);
        txtM = findViewById(R.id.txtM);
    }

    private void addEvents() {
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }
        
        btnDel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String formular = edtFormular.getText().toString();
                if (formular.length() > 0) {
                    String new_formular = formular.substring(0, formular.length() - 1);
                    edtFormular.setText(new_formular);
                    edtFormular.setSelection(new_formular.length());
                }
            }
        });
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String formula = edtFormular.getText().toString();
                if (formula.isEmpty()) return;
                try {
                    // Tiền xử lý biểu thức
                    String processedFormula = formula.replace("÷", "/")
                            .replace("×", "*")
                            .replace("−", "-")
                            .replace("%", "/100"); // Chuyển % thành phép chia 100

                    // Sử dụng exp4j để tính toán đúng thứ tự toán tử
                    Expression expression = new ExpressionBuilder(processedFormula).build();
                    double resultValue = expression.evaluate();

                    // Định dạng hiển thị kết quả
                    String resultStr;
                    if (resultValue == (long) resultValue) {
                        resultStr = String.valueOf((long) resultValue);
                    } else {
                        resultStr = String.valueOf(resultValue);
                    }
                    
                    edtFormular.setText(resultStr);
                    edtFormular.setSelection(resultStr.length());
                } catch (Exception e) {
                    Toast.makeText(CalculatorActivity.this, "Biểu thức không hợp lệ", Toast.LENGTH_SHORT).show();
                }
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
        String val = btn.getText().toString();
        String current = edtFormular.getText().toString();

        // Kiểm tra nếu là toán tử
        if (val.matches("[\\+\\−\\×\\÷]")) {
            if (current.isEmpty()) return; // Không bắt đầu bằng toán tử
            char last = current.charAt(current.length() - 1);
            if (String.valueOf(last).matches("[\\+\\−\\×\\÷]")) {
                // Thay thế toán tử cũ bằng toán tử mới
                edtFormular.setText(current.substring(0, current.length() - 1) + val);
                edtFormular.setSelection(edtFormular.getText().length());
                return;
            }
        }

        edtFormular.setText(current + val);
        edtFormular.setSelection(edtFormular.getText().length());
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

