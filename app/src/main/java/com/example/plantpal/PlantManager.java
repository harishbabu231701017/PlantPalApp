package com.example.plantpal;

import java.util.ArrayList;
import java.util.List;

public class PlantManager {
    private static PlantManager instance;
    private List<Plant> activePlants;
    private List<Plant> pastPlants;

    private PlantManager() {
        activePlants = new ArrayList<>();
        pastPlants = new ArrayList<>();
        
        // 5 Default Active Plants
        activePlants.add(new Plant("Aloe Vera", "Succulent", 14));
        activePlants.add(new Plant("Snake Plant", "Indoor", 10));
        activePlants.add(new Plant("Peace Lily", "Indoor", 4));
        activePlants.add(new Plant("Spider Plant", "Indoor", 7));
        activePlants.add(new Plant("Cactus", "Desert", 21));

        // Default Past Plants (Memory)
        pastPlants.add(new Plant("Old Bonsai", "Tree", 7));
        pastPlants.add(new Plant("Dying Fern", "Indoor", 2));
        pastPlants.add(new Plant("First Rose", "Flower", 3));
    }

    public static synchronized PlantManager getInstance() {
        if (instance == null) {
            instance = new PlantManager();
        }
        return instance;
    }

    public List<Plant> getPlants() {
        return activePlants;
    }

    public List<Plant> getPastPlants() {
        return pastPlants;
    }

    public void addPlant(Plant plant) {
        activePlants.add(plant);
    }

    public void removePlant(int index) {
        if (index >= 0 && index < activePlants.size()) {
            pastPlants.add(activePlants.remove(index));
        }
    }
}