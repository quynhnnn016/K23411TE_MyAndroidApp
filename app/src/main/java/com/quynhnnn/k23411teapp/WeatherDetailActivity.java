package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.quynhnnn.models.Province;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WeatherDetailActivity extends AppCompatActivity {

    TextView txtProvinceName, txtTemperature, txtStatus, txtHumidity, txtWind;
    ProgressBar progressBarWeather;
    LinearLayout layoutWeatherInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather_detail);

        txtProvinceName = findViewById(R.id.txtProvinceName);
        txtTemperature = findViewById(R.id.txtTemperature);
        txtStatus = findViewById(R.id.txtStatus);
        txtHumidity = findViewById(R.id.txtHumidity);
        txtWind = findViewById(R.id.txtWind);
        progressBarWeather = findViewById(R.id.progressBarWeather);
        layoutWeatherInfo = findViewById(R.id.layoutWeatherInfo);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("PROVINCE")) {
            Province province = (Province) intent.getSerializableExtra("PROVINCE");
            if (province != null) {
                txtProvinceName.setText(province.getName());
                loadWeather(province.getId());
            }
        }
    }

    private void loadWeather(String provinceId) {
        progressBarWeather.setVisibility(View.VISIBLE);
        layoutWeatherInfo.setVisibility(View.GONE);

        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    String urlString = "https://eth2.cnnd.vn/ajax/weatherinfo/" + provinceId + ".htm";
                    URL url = new URL(urlString);
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("GET");

                    BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    StringBuilder result = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        result.append(line);
                    }
                    reader.close();

                    String jsonResponse = result.toString();
                    JSONObject rootObject = new JSONObject(jsonResponse);
                    JSONObject dataOuter = rootObject.getJSONObject("Data");
                    JSONObject dataInner = dataOuter.getJSONObject("data");
                    JSONObject dataInfo = dataInner.getJSONObject("datainfo");

                    final String temperature = dataInfo.getInt("temperature") + "°C";
                    final String status = dataInfo.getString("status");
                    final String humidity = "Độ ẩm: " + dataInfo.getString("humidity");
                    
                    JSONObject windObj = dataInfo.getJSONObject("wind");
                    final String wind = "Gió: " + windObj.getString("index") + " " + windObj.getString("unit");

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            progressBarWeather.setVisibility(View.GONE);
                            layoutWeatherInfo.setVisibility(View.VISIBLE);
                            txtTemperature.setText(temperature);
                            txtStatus.setText(status);
                            txtHumidity.setText(humidity);
                            txtWind.setText(wind);
                        }
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            progressBarWeather.setVisibility(View.GONE);
                            Toast.makeText(WeatherDetailActivity.this, "Lỗi khi lấy dữ liệu thời tiết", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }
}
