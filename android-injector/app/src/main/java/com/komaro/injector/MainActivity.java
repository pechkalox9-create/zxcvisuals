package com.komaro.injector;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private GradientDrawable bg(int a, int b, int radius) {
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{a,b});
        d.setCornerRadius(dp(radius)); return d;
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(17,10,31));
        getWindow().setNavigationBarColor(Color.BLACK);
        showStart();
    }
    private void showStart() {
        FrameLayout root = new FrameLayout(this);
        root.setBackground(bg(Color.rgb(17,10,31), Color.rgb(53,18,83), 0));
        TextView title = new TextView(this);
        title.setText("KOMARO\nINJECTOR");
        title.setTextColor(Color.WHITE); title.setTextSize(34); title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER); title.setLetterSpacing(0.08f);
        FrameLayout.LayoutParams tp = new FrameLayout.LayoutParams(-1, dp(150), Gravity.CENTER);
        tp.bottomMargin = dp(130); root.addView(title,tp);
        Button start = new Button(this);
        start.setText("СТАРТ"); start.setTextSize(18); start.setTextColor(Color.WHITE);
        start.setAllCaps(false); start.setBackground(bg(Color.rgb(151,57,230), Color.rgb(91,35,160), 24));
        FrameLayout.LayoutParams bp = new FrameLayout.LayoutParams(dp(240), dp(64), Gravity.CENTER);
        bp.topMargin = dp(110); root.addView(start,bp);
        start.setOnClickListener(v -> showSplash());
        setContentView(root);
    }
    private void showSplash() {
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        FrameLayout root = new FrameLayout(this);
        root.setBackground(bg(Color.rgb(23,9,36), Color.rgb(76,22,105), 0));
        TextView poster = new TextView(this);
        poster.setText("KOMARO\n\nINJECTOR\n\nACCESS GRANTED");
        poster.setGravity(Gravity.CENTER); poster.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        poster.setTextColor(Color.WHITE); poster.setTextSize(30); poster.setTypeface(Typeface.DEFAULT_BOLD);
        poster.setBackground(bg(Color.rgb(54,22,78), Color.rgb(113,44,145), 18));
        FrameLayout.LayoutParams pp = new FrameLayout.LayoutParams(-1, -1);
        pp.setMargins(dp(22), dp(42), dp(22), dp(42)); root.addView(poster,pp);
        root.setOnClickListener(v -> { getWindow().getDecorView().setSystemUiVisibility(0); showStart(); });
        setContentView(root);
    }
}
