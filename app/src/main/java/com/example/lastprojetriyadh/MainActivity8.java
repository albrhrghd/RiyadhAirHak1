package com.example.lastprojetriyadh;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.content.Intent;
public class MainActivity8 extends AppCompatActivity {

    Button btnViewWishlist, btnCreatePlan;
    ImageView imgPlane;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main8);

        imgPlane = findViewById(R.id.imgPlane);
        btnViewWishlist = findViewById(R.id.btnViewWishlist);
        btnCreatePlan = findViewById(R.id.btnCreatePlan);

        // ✅ زر View Wishlist → يفتح Activity9
        btnViewWishlist.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity8.this, MainActivity9.class);
            startActivity(i);
        });

        // ✅ زر Create Plan → يفتح Activity10
        btnCreatePlan.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity8.this, MainActivity10.class);
            startActivity(i);
        });
    }
}
