package com.example.simplegreetingapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button button = findViewById(R.id.button);
        EditText name = findViewById(R.id.name);

        button.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                String text = name.getText().toString();
                Toast.makeText(MainActivity.this, "Greetings " + text, Toast.LENGTH_SHORT).show();
            }
        });

    }
}