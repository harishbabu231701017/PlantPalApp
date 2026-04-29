package com.example.plantpal;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        findViewById(R.id.addPlantBtn).setOnClickListener(v ->
                startActivity(new Intent(this, AddPlantActivity.class)));

        findViewById(R.id.ourPlantsBtn).setOnClickListener(v ->
                startActivity(new Intent(this, OurPlantsActivity.class)));

        findViewById(R.id.remindersBtn).setOnClickListener(v ->
                startActivity(new Intent(this, RemindersActivity.class)));

        findViewById(R.id.tipsBtn).setOnClickListener(v ->
                startActivity(new Intent(this, TipsActivity.class)));

        findViewById(R.id.growthTrackingCard).setOnClickListener(v ->
                startActivity(new Intent(this, GrowthTrackingActivity.class)));

        findViewById(R.id.memoryBtn).setOnClickListener(v ->
                startActivity(new Intent(this, PastPlantsActivity.class)));
    }
}