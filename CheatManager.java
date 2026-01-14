package com.exumtools.fortnitecheat;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

import java.util.HashMap;
import java.util.Map;

public class CheatManager extends Service {
    private static final String TAG = "CheatManager";
    private Map<String, Boolean> cheatToggles = new HashMap<>();

    public CheatManager() {
    }

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "CheatManager created.");
        cheatToggles.put("god_mode", false);
        cheatToggles.put("fly", false);
        cheatToggles.put("fast_shoot", false);
        cheatToggles.put("tp_all", false);
        cheatToggles.put("aimbot", false);
        cheatToggles.put("esp", false);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String action = extras.getString("action");
            String toggle = extras.getString("toggle");

            if (action != null && toggle != null) {
                cheatToggles.put(toggle, !cheatToggles.get(toggle));
                Log.d(TAG, "Toggled " + toggle + " to " + cheatToggles.get(toggle));
            }
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "CheatManager destroyed.");
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
