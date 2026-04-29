package com.example.plantpal;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class AddPlantActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_plant);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Add New Plant");
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        EditText nameEdit = findViewById(R.id.plantNameEdit);
        EditText typeEdit = findViewById(R.id.plantTypeEdit);
        EditText freqEdit = findViewById(R.id.waterFreqEdit);

        findViewById(R.id.saveBtn).setOnClickListener(v -> {
            String name = nameEdit.getText().toString();
            String type = typeEdit.getText().toString();
            String freqStr = freqEdit.getText().toString();

            if (name.isEmpty() || type.isEmpty() || freqStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int freq = Integer.parseInt(freqStr);
            PlantManager.getInstance().addPlant(new Plant(name, type, freq));
            
            Toast.makeText(this, "Plant Saved! 🌱", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}