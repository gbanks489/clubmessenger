package com.cluborbit.messenger.app;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.firebase.FirebaseApp;

public class PlayerChatApplication extends Application implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "PlayerChatApp";

    private int startedActivities = 0;

    @Override
    public void onCreate() {
        super.onCreate();
        FirebaseApp firebaseApp = FirebaseApp.initializeApp(this);
        Log.i(TAG, "Application created. firebaseInitialized=" + (firebaseApp != null));
        registerActivityLifecycleCallbacks(this);
    }

    @Override
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
        Log.d(TAG, "Activity created: " + activity.getClass().getSimpleName());
    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {
        startedActivities += 1;
        if (startedActivities == 1) {
            Log.i(TAG, "App moved to foreground via " + activity.getClass().getSimpleName());
        }
    }

    @Override
    public void onActivityResumed(@NonNull Activity activity) {
        Log.d(TAG, "Activity resumed: " + activity.getClass().getSimpleName());
    }

    @Override
    public void onActivityPaused(@NonNull Activity activity) {
        Log.d(TAG, "Activity paused: " + activity.getClass().getSimpleName());
    }

    @Override
    public void onActivityStopped(@NonNull Activity activity) {
        startedActivities = Math.max(0, startedActivities - 1);
        if (startedActivities == 0 && !activity.isChangingConfigurations()) {
            Log.i(TAG, "App moved to background from " + activity.getClass().getSimpleName());
        }
    }

    @Override
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {
    }

    @Override
    public void onActivityDestroyed(@NonNull Activity activity) {
        Log.d(TAG, "Activity destroyed: " + activity.getClass().getSimpleName());
    }
}