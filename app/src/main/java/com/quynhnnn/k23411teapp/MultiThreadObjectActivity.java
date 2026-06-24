package com.quynhnnn.k23411teapp;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.quynhnnn.models.DataWarehouse;
import com.quynhnnn.models.Product;

import java.util.ArrayList;

public class MultiThreadObjectActivity extends AppCompatActivity {
    EditText edtNumberProduct;
    TextView txtPercent;
    ProgressBar progressBarPercent;
    ListView lvProduct;
    Button btnDownload;
    ArrayList<Product> products;
    ArrayAdapter<Product> adapterProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_multi_thread_object);
        addViews();
        addEvent();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void addEvent() {
        btnDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                processDownloadProduct();
            }
        });

        lvProduct.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                if(i>=0 && i<products.size())
                {
                    products.remove(i);
                    adapterProduct.notifyDataSetChanged();
                    return true;
                }
                return false;
            }
        });
    }

    //Main Thread
    Handler mainThread = new Handler(new Handler.Callback() {
        @Override
        public boolean handleMessage(@NonNull Message message) {
            int percent = message.arg1;
            txtPercent.setText(percent+"%");
            progressBarPercent.setProgress(percent);
            if(message.obj!= null)
            {
                Product product = (Product) message.obj;
                products.add(product);
                adapterProduct.notifyDataSetChanged();
            }
            if (percent == 100)
            {
                Toast.makeText(MultiThreadObjectActivity.this, "Download complete", Toast.LENGTH_SHORT).show();
            }
            return false;
        }
    });

    private void processDownloadProduct() {
        int n = Integer.parseInt(edtNumberProduct.getText().toString());
        // tieu trinh
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < n; i++)
                {
                    Product product = DataWarehouse.downloadProduct(i);
                    int percent = (i+1)*100/n;
                    //lay message tu Mainthread
                    Message message = mainThread.obtainMessage();
                    //gan cac gia tri cho message
                    message.arg1 = percent;
                    message.obj=product;
                    //gui lai message cho mainthread
                    mainThread.sendMessage(message);
                    // can tam dung tieu trinh de cac tien trinh khac co the thuc hien
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                Message finalMessage = mainThread.obtainMessage();
                finalMessage.arg1 = 100;
                mainThread.sendMessage(finalMessage);
            }
        });
        thread.start(); //kich hoat tieu trinh de chay long time task

    }

    private void addViews() {
        edtNumberProduct = findViewById(R.id.edtNumberProduct);
        txtPercent = findViewById(R.id.txtPercent);
        progressBarPercent = findViewById(R.id.progressBarPercent);
        lvProduct = findViewById(R.id.lvProduct);
        btnDownload = findViewById(R.id.btnDownload);
        products = new ArrayList<>();
        adapterProduct = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, products);
        lvProduct.setAdapter(adapterProduct);

    }
}