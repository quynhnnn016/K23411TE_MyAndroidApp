package com.quynhnnn.k23411teapp;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MultiThreadActivity extends AppCompatActivity {
    EditText edtNumberButton;
    TextView txtPercent;
    ProgressBar progressBarPercent;
    LinearLayout linearLayoutButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_multi_thread);
        AddViews();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void AddViews() {
        edtNumberButton = findViewById(R.id.edtNumberButton);
        txtPercent = findViewById(R.id.txtPercent);
        progressBarPercent = findViewById(R.id.progressBarPercent);
        linearLayoutButton = findViewById(R.id.linearLayoutButton);
    }
    Handler mainThread = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message msg) {
            int value = msg.arg1;
            int percent = msg.arg2;
            txtPercent.setText(percent+"%");
            progressBarPercent.setProgress(percent);

            Button button = new Button(MultiThreadActivity.this);
            button.setWidth(300);
            button.setHeight(50);
            button.setText(value+"");
            linearLayoutButton.addView(button);

            button.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Button b = (Button) v;
                    b.setTextColor(Color.RED);
                }
            });
            return true;
        }
    });
    public void processMultiThreading(View view) {
        int n = Integer.parseInt(edtNumberButton.getText().toString());
        linearLayoutButton.removeAllViews(); // Xóa các button cũ nếu có
        progressBarPercent.setProgress(0); // Reset progress bar

        //khai bao tieu trinh (da tien trinh chay background longtime
        Thread th = new Thread(new Runnable() {
            @Override
            public void run() {
                //xu ly longtime task o day
                //trong nay khong truy xuat toi bat ky bien (Views) GUI nao
                //no phai gui thong diep ve cho MainThread xu ly visualization
                for (int i = 1; i <= n; i++) {
                    try {
                        Thread.sleep(100); // Giả lập xử lý tốn thời gian
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    Message message = mainThread.obtainMessage();
                    //gan gia tri moi cho message
                    message.arg1 = i; // gia tri vao arg1
                    message.arg2 = (i * 100) / n; // ti le vao arg2
                    //gui message toi MainThread
                    mainThread.sendMessage(message);
                }
            }
        });
        //kich hoat tieu trinh:
        th.start();
    }

}