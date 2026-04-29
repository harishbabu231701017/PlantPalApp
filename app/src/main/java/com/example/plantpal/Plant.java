package com.example.plantpal;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Plant implements Serializable {
    private String name;
    private String type;
    private int waterFrequencyDays;
    private long lastWateredTime;
    private long creationTime;
    private List<String> photoPaths;

    public Plant(String name, String type, int waterFrequencyDays) {
        this.name = name;
        this.type = type;
        this.waterFrequencyDays = waterFrequencyDays;
        this.lastWateredTime = System.currentTimeMillis();
        this.creationTime = System.currentTimeMillis();
        this.photoPaths = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public int getWaterFrequencyDays() { return waterFrequencyDays; }
    public long getLastWateredTime() { return lastWateredTime; }
    public long getCreationTime() { return creationTime; }
    public List<String> getPhotoPaths() { return photoPaths; }

    public void addPhoto(String path) {
        photoPaths.add(path);
    }

    public void waterPlant() {
        this.lastWateredTime = System.currentTimeMillis();
    }

    public long getNextWateringTime() {
        return lastWateredTime + (waterFrequencyDays * 24L * 60L * 60L * 1000L);
    }

    public String getAge() {
        long ageMillis = System.currentTimeMillis() - creationTime;
        long days = ageMillis / (24 * 60 * 60 * 1000);
        if (days == 0) return "Newborn";
        return days + " days old";
    }
}