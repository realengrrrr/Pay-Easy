package com.example.payeasy;

import android.app.Activity;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

public class AddMoneyActivity extends Activity {
    private EditText amount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);
        findViewById(R.id.back).setOnClickListener(v -> finish());
        amount = findViewById(R.id.amount);
        setQuickAmount(R.id.a500, "500");
        setQuickAmount(R.id.a1000, "1000");
        setQuickAmount(R.id.a2000, "2000");
        setQuickAmount(R.id.a5000, "5000");

        findViewById(R.id.pay).setOnClickListener(v -> {
            String value = amount.getText().toString();
            if (value.isEmpty() || Integer.parseInt(value) == 0) {
                amount.setError("Enter amount");
                return;
            }
            // demo only, no real payment happens here
            Toast.makeText(this, "Demo: \u20B9" + value + " added", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private void setQuickAmount(int id, String value) {
        findViewById(id).setOnClickListener(v -> amount.setText(value));
    }
}
