package com.example.payeasy;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;

public class HomeActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        findViewById(R.id.add).setOnClickListener(v ->
                startActivity(new Intent(this, AddMoneyActivity.class)));
        findViewById(R.id.scan).setOnClickListener(v ->
                startActivity(new Intent(this, ScanActivity.class)));
        findViewById(R.id.scanTab).setOnClickListener(v ->
                startActivity(new Intent(this, ScanActivity.class)));
        findViewById(R.id.send).setOnClickListener(v ->
                startActivity(new Intent(this, SendMoneyActivity.class)));
        findViewById(R.id.bank).setOnClickListener(v ->
                startActivity(new Intent(this, SendMoneyActivity.class)));
        findViewById(R.id.history).setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));
        findViewById(R.id.txnTab).setOnClickListener(v ->
                startActivity(new Intent(this, HistoryActivity.class)));
        findViewById(R.id.profile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }
}
