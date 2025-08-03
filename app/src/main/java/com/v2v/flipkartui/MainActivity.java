package com.v2v.flipkartui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnRemove, btnSave, btnBuy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Make sure your XML file is named activity_main.xml

        // Initialize buttons
        btnRemove = findViewById(R.id.btn_remove);
        btnSave = findViewById(R.id.btn_save);
        btnBuy = findViewById(R.id.btn_buy);

        // Set actions
        btnRemove.setOnClickListener(v -> {
            Toast.makeText(this, "Item removed from cart", Toast.LENGTH_SHORT).show();
        });

        btnSave.setOnClickListener(v -> {
            Toast.makeText(this, "Item saved for later", Toast.LENGTH_SHORT).show();
        });

        btnBuy.setOnClickListener(v -> {
            Toast.makeText(this, "Proceeding to buy now", Toast.LENGTH_SHORT).show();
        });
    }
}