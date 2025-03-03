package edu.sjsu.android.project2zaybasyed;

import static android.view.Surface.ROTATION_0;
import static android.view.Surface.ROTATION_180;
import static android.view.Surface.ROTATION_270;
import static android.view.Surface.ROTATION_90;

import android.content.Context;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.display.DisplayManager;
import android.view.Display;

public class MyListener implements SensorEventListener {
    private Display display;
    private float x, y;
    private long timestamp;

    public MyListener(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService(Context.DISPLAY_SERVICE);
        display = displayManager.getDisplay(Display.DEFAULT_DISPLAY);
        x = 0f;
        y = 0f;
        timestamp = 0;
    }

    @Override
    public void onSensorChanged(SensorEvent sensorEvent) {
        timestamp = sensorEvent.timestamp;
        int rotation = display.getRotation();
        if (rotation == ROTATION_0) {
            x = sensorEvent.values[0];
            y = sensorEvent.values[1];
        } else if (rotation == ROTATION_90) {
            x = -sensorEvent.values[1];
            y = sensorEvent.values[0];
        } else if (rotation == ROTATION_180) {
            x = -sensorEvent.values[0];
            y = -sensorEvent.values[1];
        } else if (rotation == ROTATION_270) {
            x = sensorEvent.values[1];
            y = -sensorEvent.values[0];
        }
    }

    @Override
    public void onAccuracyChanged(android.hardware.Sensor sensor, int accuracy) {}

    public float getX() { return x; }
    public float getY() { return y; }
    public long getTimestamp() { return timestamp; }
}

