package com.example.lastprojetriyadh;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;


public class MainActivity7 extends AppCompatActivity {
    TextView txtTitle, txtPlaceName, txtDescription;
    ImageView imgPlace, btnLike, btnLikePlan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main7);

        txtTitle = findViewById(R.id.txtTitle);
        txtPlaceName = findViewById(R.id.txtPlaceName);
        txtDescription = findViewById(R.id.txtDescription);
        imgPlace = findViewById(R.id.imgPlace);
        btnLike = findViewById(R.id.btnLike);
        btnLikePlan = findViewById(R.id.btnLikePlan);

        // عنوان عام للصفحة
        txtTitle.setText("London Attractions");
        txtPlaceName.setText("London — Landmarks & What's On");

        // صورة لندن
        imgPlace.setImageResource(R.drawable.london_placeholder);

        // ------------ النص الكامل ------------
        String descriptionText =
                "⭐ Top Landmarks:\n" +
                        "• Big Ben & Houses of Parliament – The classic clocktower by the River Thames.\n" +
                        "• Tower Bridge & Tower of London – Iconic bridge and historic fortress with the Crown Jewels.\n" +
                        "• Buckingham Palace – The King’s official London residence.\n" +
                        "• London Eye – Giant observation wheel with 360° skyline views.\n" +
                        "• Hyde Park & Kensington Gardens – Green parks perfect for walks.\n\n" +

                        "🎉 Latest Events in London (Winter 2025):\n" +
                        "• Hyde Park Winter Wonderland (14 Nov – 1 Jan):\n" +
                        "  Christmas rides, markets, ice skating, and festive food.\n\n" +
                        "• Christmas at Kew (14 Nov – 4 Jan):\n" +
                        "  Magical light trail and illuminated gardens.\n\n" +
                        "• London Jazz Festival (November):\n" +
                        "  Ten days of concerts across top venues.\n\n" +
                        "• West End Shows:\n" +
                        "  World-class musicals and plays all season.\n\n" +
                        "London is perfect right now: lights, markets, concerts, cozy cafés — everything in one magical city. ✨";

        txtDescription.setText(descriptionText);

        // ⭐ ربط زر القلب → Activity 8
        btnLike.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity7.this, MainActivity8.class);
            startActivity(i);
        });

        // ⭐ ربط زر الـ PLAN → Activity 10
        btnLikePlan.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity7.this, MainActivity10.class);
            startActivity(i);
        });
    }
}