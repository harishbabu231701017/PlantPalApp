package com.example.plantpal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PastPlantsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_past_plants);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Plant Memory");
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.pastPlantsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        List<Plant> pastPlants = PlantManager.getInstance().getPastPlants();
        recyclerView.setAdapter(new PastPlantAdapter(pastPlants));
    }

    private static class PastPlantAdapter extends RecyclerView.Adapter<PastPlantAdapter.ViewHolder> {
        private final List<Plant> plants;

        public PastPlantAdapter(List<Plant> plants) {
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
            holder.typeText.setText(plant.getType());
            holder.ageText.setText("Cherished for " + plant.getAge());
            holder.freqText.setText("Resting");
            holder.removeBtn.setVisibility(View.GONE);
            holder.iconText.setText("🌸");
        }

        @Override
        public int getItemCount() {
            return plants.size();
        }

        public static class ViewHolder extends RecyclerView.ViewHolder {
            TextView nameText, typeText, ageText, freqText, iconText;
            ImageButton removeBtn;
            public ViewHolder(View view) {
                super(view);
                nameText = view.findViewById(R.id.plantNameText);
                typeText = view.findViewById(R.id.plantTypeText);
                ageText = view.findViewById(R.id.plantAgeText);
                freqText = view.findViewById(R.id.waterFreqText);
                removeBtn = view.findViewById(R.id.removeBtn);
                iconText = view.findViewById(R.id.plantIcon);
            }
        }
    }
}