package com.harris.set5;

// Name: Harris Jima | Student ID: 54824 | Set: 5

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class StartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        Button btnStart = findViewById(R.id.btnStart);
        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(this, GameActivity.class);
            // Always start a fresh game from the Start screen
            intent.putExtra(GameActivity.EXTRA_RESUME, false);
            startActivity(intent);
        });
    }
}
