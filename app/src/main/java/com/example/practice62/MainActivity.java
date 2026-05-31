package com.example.practice62;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnJson = findViewById(R.id.btnJson);
        Button btnProvider = findViewById(R.id.btnProvider);

        btnJson.setOnClickListener(v -> startActivity(new Intent(this, JsonActivity.class)));
        btnProvider.setOnClickListener(v -> startActivity(new Intent(this, ProviderActivity.class)));
    }
}
