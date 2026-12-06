package com.fhasanli.lab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnOpenSecondActivity = findViewById(R.id.btnOpenSecondActivity);
        Button btnOpenWebsite = findViewById(R.id.btnOpenWebsite);
        Button btnShowLocation = findViewById(R.id.btnShowLocation);

        // Explicit Intent: Launch SecondActivity and pass data
        btnOpenSecondActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("MESSAGE", "Message sent from MainActivity");
                startActivity(intent);
            }
        });

        // Implicit Intent: Open a website in web browser
        btnOpenWebsite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri uri = Uri.parse("https://www.android.com");
                Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                startActivity(intent);
            }
        });

        // Implicit Intent: Open geographic location in map app
        btnShowLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Uri geoUri = Uri.parse("geo:50.3217,19.1949");
                Intent intent = new Intent(Intent.ACTION_VIEW, geoUri);
                startActivity(intent);
            }
        });
    }
}
