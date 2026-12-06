package com.fhasanli.lab;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvReceivedMessage = findViewById(R.id.tvReceivedMessage);
        Button btnReturn = findViewById(R.id.btnReturn);

        // Retrieve data passed via Explicit Intent
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("MESSAGE")) {
            String message = intent.getStringExtra("MESSAGE");
            tvReceivedMessage.setText(message);
        }

        // Return button finishes current activity and returns to MainActivity
        btnReturn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
