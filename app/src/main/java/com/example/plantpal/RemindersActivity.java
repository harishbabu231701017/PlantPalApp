package com.example.plantpal;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.List;
import java.util.Locale;

public class RemindersActivity extends AppCompatActivity {

    private final Handler handler = new Handler();
    private Runnable updateTimerRunnable;
    private ReminderAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminders);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Watering Schedule");
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.remindersRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Plant> plants = PlantManager.getInstance().getPlants();
        adapter = new ReminderAdapter(plants);
        recyclerView.setAdapter(adapter);

        updateTimerRunnable = new Runnable() {
            @Override
            public void run() {
                adapter.notifyDataSetChanged();
                handler.postDelayed(this, 1000);
            }
        };
        handler.post(updateTimerRunnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateTimerRunnable);
    }

    private class ReminderAdapter extends RecyclerView.Adapter<ReminderAdapter.ViewHolder> {
        private final List<Plant> plants;

        public ReminderAdapter(List<Plant> plants) {
            this.plants = plants;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reminder, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Plant plant = plants.get(position);
            holder.nameText.setText(plant.getName());

            long now = System.currentTimeMillis();
            long next = plant.getNextWateringTime();
            long last = plant.getLastWateredTime();
            long totalWindow = next - last;
            long timePassed = now - last;
            
            int progress = (int) ((timePassed * 100) / totalWindow);
            holder.progressIndicator.setProgress(Math.min(100, progress));

            long diff = next - now;
            if (diff > 0) {
                long seconds = diff / 1000 % 60;
                long minutes = diff / (60 * 1000) % 60;
                long hours = diff / (60 * 60 * 1000) % 24;
                long days = diff / (24 * 60 * 60 * 1000);

                String timeStr = String.format(Locale.getDefault(), "Next watering: %dd %02dh %02dm %02ds", days, hours, minutes, seconds);
                holder.timerText.setText(timeStr);
                holder.timerText.setTextColor(getResources().getColor(R.color.accent));
            } else {
                holder.timerText.setText("Status: Needs Water Now! 🌱");
                holder.timerText.setTextColor(0xFFFF5252); // Material Red
            }

            holder.waterBtn.setOnClickListener(v -> {
                plant.waterPlant();
                notifyItemChanged(position);
                Toast.makeText(RemindersActivity.this, plant.getName() + " Refreshed! 💧", Toast.LENGTH_SHORT).show();
            });
        }

        @Override
        public int getItemCount() {
            return plants.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            TextView nameText, timerText;
            LinearProgressIndicator progressIndicator;
            MaterialButton waterBtn;

            public ViewHolder(View view) {
                super(view);
                nameText = view.findViewById(R.id.plantNameText);
                timerText = view.findViewById(R.id.timerText);
                progressIndicator = view.findViewById(R.id.wateringProgress);
                waterBtn = view.findViewById(R.id.waterDoneBtn);
            }
        }
    }
}