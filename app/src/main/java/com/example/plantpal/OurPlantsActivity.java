package com.example.plantpal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OurPlantsActivity extends AppCompatActivity {

    private PlantAdapter adapter;
    private List<Plant> plants;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_our_plants);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("My Garden");
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.plantsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        plants = PlantManager.getInstance().getPlants();
        adapter = new PlantAdapter(plants);
        recyclerView.setAdapter(adapter);
    }

    private class PlantAdapter extends RecyclerView.Adapter<PlantAdapter.ViewHolder> {
        private final List<Plant> plants;

        public PlantAdapter(List<Plant> plants) {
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
            holder.ageText.setText(plant.getAge());
            holder.freqText.setText(plant.getWaterFrequencyDays() + "d");

            holder.removeBtn.setOnClickListener(v -> {
                int currentPos = holder.getAdapterPosition();
                Plant removedPlant = plants.get(currentPos);
                PlantManager.getInstance().removePlant(currentPos);
                notifyItemRemoved(currentPos);
                Toast.makeText(OurPlantsActivity.this, removedPlant.getName() + " moved to Memories 🌸", Toast.LENGTH_SHORT).show();
            });
        }

        @Override
        public int getItemCount() {
            return plants.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            TextView nameText, typeText, ageText, freqText;
            ImageButton removeBtn;
            public ViewHolder(View view) {
                super(view);
                nameText = view.findViewById(R.id.plantNameText);
                typeText = view.findViewById(R.id.plantTypeText);
                ageText = view.findViewById(R.id.plantAgeText);
                freqText = view.findViewById(R.id.waterFreqText);
                removeBtn = view.findViewById(R.id.removeBtn);
            }
        }
    }
}