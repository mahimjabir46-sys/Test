package com.khatighor.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AnimationUtils;

public class SplashActivity extends Activity {
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable next = () -> {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    };

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_splash);
        findViewById(R.id.brand).startAnimation(AnimationUtils.loadAnimation(this, R.anim.pop));
    }
    @Override protected void onResume() { super.onResume(); handler.postDelayed(next, 2200); }
    @Override protected void onPause() { super.onPause(); handler.removeCallbacks(next); }
}
