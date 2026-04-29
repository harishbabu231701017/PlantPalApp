package com.example.plantpal;

import android.os.Bundle;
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
import java.util.List;

public class GrowthTrackingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_growth_tracking);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Growth Tracking");
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.growthRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Plant> plants = PlantManager.getInstance().getPlants();
        recyclerView.setAdapter(new GrowthAdapter(plants));
    }

    private class GrowthAdapter extends RecyclerView.Adapter<GrowthAdapter.ViewHolder> {
        private final List<Plant> plants;

        GrowthAdapter(List<Plant> plants) {
            this.plants = plants;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_plant, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Plant plant = plants.get(position);
            holder.nameText.setText(plant.getName());
            holder.typeText.setText("Photos tracked: " + plant.getPhotoPaths().size());
            holder.ageText.setText(plant.getAge());
            holder.freqText.setText("📸 Add");

            holder.itemView.setOnClickListener(v -> {
                plant.addPhoto("mock_path_" + System.currentTimeMillis());
                notifyItemChanged(position);
                Toast.makeText(GrowthTrackingActivity.this, "Growth photo recorded for " + plant.getName() + "! 📸", Toast.LENGTH_SHORT).show();
            });
        }

        @Override
        public int getItemCount() {
            return plants.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView nameText, typeText, ageText, freqText;
            ViewHolder(View view) {
                super(view);
                nameText = view.findViewById(R.id.plantNameText);
                typeText = view.findViewById(R.id.plantTypeText);
                ageText = view.findViewById(R.id.plantAgeText);
                freqText = view.findViewById(R.id.waterFreqText);
            }
        }
    }
}