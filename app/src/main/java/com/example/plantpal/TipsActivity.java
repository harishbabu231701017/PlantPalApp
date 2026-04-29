package com.example.plantpal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TipsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tips);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Care Guides");
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.tipsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Tip> tips = new ArrayList<>();
        tips.add(new Tip("💡", "Light Matters", "Most plants need bright, indirect sunlight. Avoid placing them in direct scorching sun."));
        tips.add(new Tip("💧", "Check the Soil", "Finger test! Stick your finger 1-2 inches into the soil. If it's dry, it's time to water."));
        tips.add(new Tip("🌬️", "Humidity", "Tropical plants love humidity. Mist them occasionally or use a pebble tray."));

        List<Plant> userPlants = PlantManager.getInstance().getPlants();
        Set<String> typesAdded = new HashSet<>();
        for (Plant plant : userPlants) {
            String type = plant.getType().toLowerCase();
            if (type.contains("succulent") && !typesAdded.contains("succulent")) {
                tips.add(new Tip("🌵", "Succulent Care", "Succulents store water in leaves. Let soil dry completely between waterings."));
                typesAdded.add("succulent");
            } else if (type.contains("indoor") && !typesAdded.contains("indoor")) {
                tips.add(new Tip("🏠", "Indoor Plant Care", "Keep away from cold drafts and heaters. Rotate every few weeks for even growth."));
                typesAdded.add("indoor");
            }
        }

        recyclerView.setAdapter(new TipsAdapter(tips));
    }

    private static class Tip {
        String icon, title, description;
        Tip(String icon, String title, String description) {
            this.icon = icon;
            this.title = title;
            this.description = description;
        }
    }

    private static class TipsAdapter extends RecyclerView.Adapter<TipsAdapter.ViewHolder> {
        private final List<Tip> tips;
        TipsAdapter(List<Tip> tips) { this.tips = tips; }
        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tip, parent, false);
            return new ViewHolder(view);
        }
        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Tip tip = tips.get(position);
            holder.iconText.setText(tip.icon);
            holder.titleText.setText(tip.title);
            holder.descText.setText(tip.description);
        }
        @Override
        public int getItemCount() { return tips.size(); }
        static class ViewHolder extends RecyclerView.ViewHolder {
            TextView iconText, titleText, descText;
            ViewHolder(View view) {
                super(view);
                iconText = view.findViewById(R.id.tipIcon);
                titleText = view.findViewById(R.id.tipTitle);
                descText = view.findViewById(R.id.tipDescription);
            }
        }
    }
}