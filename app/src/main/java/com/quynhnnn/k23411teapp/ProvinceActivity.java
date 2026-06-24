package com.quynhnnn.k23411teapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.quynhnnn.models.Province;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProvinceActivity extends AppCompatActivity {

    ListView lvProvince;
    ProgressBar progressBarProvince;
    ArrayList<Province> provinceList;
    ArrayAdapter<Province> provinceAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_province);

        lvProvince = findViewById(R.id.lvProvince);
        progressBarProvince = findViewById(R.id.progressBarProvince);
        
        provinceList = new ArrayList<>();
        provinceAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, provinceList);
        lvProvince.setAdapter(provinceAdapter);

        lvProvince.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Province selectedProvince = provinceList.get(position);
                Intent intent = new Intent(ProvinceActivity.this, WeatherDetailActivity.class);
                intent.putExtra("PROVINCE", selectedProvince);
                startActivity(intent);
            }
        });

        loadProvinces();
    }

    private void loadProvinces() {
        progressBarProvince.setVisibility(View.VISIBLE);
        ExecutorService executor = Executors.newSingleThreadExecutor();
        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    URL url = new URL("https://thanhnien.vn/ajax-get-item-weather.htm");
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("GET");

                    BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    StringBuilder result = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        result.append(line);
                    }
                    reader.close();

                    String htmlData = result.toString();
                    
                    // Regex to parse: <li class="itemWeather" value="2347719" style="display: flex;"><div class="label">An Giang</div></li>
                    Pattern pattern = Pattern.compile("<li.*?value=\"([^\"]+)\".*?<div class=\"label\">([^<]+)</div>");
                    Matcher matcher = pattern.matcher(htmlData);

                    final ArrayList<Province> parsedList = new ArrayList<>();
                    while (matcher.find()) {
                        String id = matcher.group(1);
                        String name = matcher.group(2).trim();
                        parsedList.add(new Province(id, name));
                    }

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            progressBarProvince.setVisibility(View.GONE);
                            if (parsedList.isEmpty()) {
                                Toast.makeText(ProvinceActivity.this, "Không lấy được danh sách tỉnh thành", Toast.LENGTH_SHORT).show();
                            } else {
                                provinceList.clear();
                                provinceList.addAll(parsedList);
                                provinceAdapter.notifyDataSetChanged();
                            }
                        }
                    });

                } catch (Exception e) {
                    e.printStackTrace();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            progressBarProvince.setVisibility(View.GONE);
                            Toast.makeText(ProvinceActivity.this, "Lỗi kết nối", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });
    }
}
