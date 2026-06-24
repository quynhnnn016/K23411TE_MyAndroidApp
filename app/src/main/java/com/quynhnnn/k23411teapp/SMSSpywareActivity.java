package com.quynhnnn.k23411teapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

public class SMSSpywareActivity extends AppCompatActivity {
    TextView txtPhoneIncome, txtDateDelivery, txtMessageBody;

    BroadcastReceiver smsReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            Bundle bundle = intent.getExtras();
            if (bundle != null) {
                Object[] pdus = (Object[]) bundle.get("pdus");
                String format = bundle.getString("format");
                if (pdus != null && pdus.length > 0) {
                    StringBuilder fullMessage = new StringBuilder();
                    String sender = "";
                    long timestamp = 0;

                    for (Object pdu : pdus) {
                        SmsMessage message;
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                            message = SmsMessage.createFromPdu((byte[]) pdu, format);
                        } else {
                            message = SmsMessage.createFromPdu((byte[]) pdu);
                        }

                        if (message != null) {
                            sender = message.getOriginatingAddress();
                            timestamp = message.getTimestampMillis();
                            fullMessage.append(message.getMessageBody());
                        }
                    }

                    if (txtPhoneIncome != null) txtPhoneIncome.setText(sender);
                    if (txtDateDelivery != null) {
                        Date date = new Date(timestamp);
                        txtDateDelivery.setText(date.toString());
                    }
                    if (txtMessageBody != null) txtMessageBody.setText(fullMessage.toString());
                }
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_smsspyware);
        addViews();

        View viewMain = findViewById(R.id.main);
        if (viewMain != null) {
            ViewCompat.setOnApplyWindowInsetsListener(viewMain, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
    }

    private void addViews() {
        txtPhoneIncome = findViewById(R.id.textView7);
        txtDateDelivery = findViewById(R.id.textView11);
        txtMessageBody = findViewById(R.id.textView15);
    }

    @Override
    protected void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
        registerReceiver(smsReceiver, intentFilter);
    }

    @Override
    protected void onPause() {
        super.onPause();
        unregisterReceiver(smsReceiver);
    }
}
