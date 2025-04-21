package com.example.demo1.model.content;

public enum VideoQuality {
    HIGH(1080) , MEDIUM(720) , LOW(360);
    final private int resolution;
    VideoQuality(int resolution){
        this.resolution=resolution;
    }
    public int getResolution() {
        return resolution;
    }
}
