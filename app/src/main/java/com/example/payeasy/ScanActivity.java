package com.example.payeasy;

import android.app.Activity;
import android.os.Bundle;

public class ScanActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan);
        findViewById(R.id.back).setOnClickListener(v -> finish());

    }
}
