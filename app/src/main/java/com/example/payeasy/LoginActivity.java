package com.example.payeasy;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        EditText mobile = findViewById(R.id.mobile);
        findViewById(R.id.next).setOnClickListener(v -> {
            if (mobile.getText().toString().length() != 10) {
                mobile.setError("Enter 10 digit number");
                return;
            }
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
        findViewById(R.id.google).setOnClickListener(v ->
                Toast.makeText(this, "Google login is not added yet", Toast.LENGTH_SHORT).show());
    }
}
