package com.example.payeasy;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;

public class OnboardActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboard);
        findViewById(R.id.start).setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class)));
    }
}
