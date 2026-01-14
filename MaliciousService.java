package com.exumtools.fortnitecheat;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

import java.util.ArrayList;
import java.util.List;

public class MaliciousService extends Service {
    private static final String TAG = "MaliciousService";
    private List<AccessibilityNodeInfo> nodes;

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d(TAG, "MaliciousService started.");
        startAccessibilityService();
    }

    private void startAccessibilityService() {
        Intent intent = new Intent(this, AccessibilityService.class);
        startService(intent);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "MaliciousService destroyed.");
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
