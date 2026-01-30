package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

import androidx.appcompat.app.AlertDialog;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;

    private Button btnAdd, btnDelete;
    private int selectedPosition = -1; // to track what city selected by us



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        btnAdd = findViewById(R.id.btn_add);
        btnDelete = findViewById(R.id.btn_delete);

        String []cities = {"Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"};

        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);

        //selectcity by tapping it
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            String selectedCity = dataList.get(position);
            Toast.makeText(this, "Selected: " + selectedCity, Toast.LENGTH_SHORT).show();
        });

        btnAdd.setOnClickListener(v -> showAddCityDialog()); // add city

        btnDelete.setOnClickListener(v -> {
            if (selectedPosition == -1) {
                Toast.makeText(this, "Tap a city first to select it", Toast.LENGTH_SHORT).show();
                return;
            }
            dataList.remove(selectedPosition);
            selectedPosition = -1;
            cityAdapter.notifyDataSetChanged();
        });

        //cityAdapter.set


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
// use of LLM for getting help in showing dialogue boxes because i didnt know how to create but i wanted to make my app aesthetic
    private void showAddCityDialog() {

        EditText input = new EditText(this);
        input.setHint("enter city name");

        new AlertDialog.Builder(this)
                .setTitle("Add City")
                .setView(input)
                .setPositiveButton("CONFIRM", (dialog, which) -> {
                    String city = input.getText().toString().trim();

                    if (city.isEmpty()) {
                        Toast.makeText(this, "City name cant be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    dataList.add(city);
                    cityAdapter.notifyDataSetChanged();
                    cityList.smoothScrollToPosition(dataList.size() - 1);
                })
                .setNegativeButton("CANCEL", (dialog, which) -> dialog.dismiss())
                .show();

    }
}