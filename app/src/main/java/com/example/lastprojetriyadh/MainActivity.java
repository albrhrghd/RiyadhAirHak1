package com.example.lastprojetriyadh;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnExplore;
    ImageButton btnWishlist, btnLeaderboard, btnLocateLuggage, btnAiAssistant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnExplore = findViewById(R.id.btnExplore);
        btnWishlist = findViewById(R.id.btnWishlist);
        btnLeaderboard = findViewById(R.id.btnLeaderboard);
        btnLocateLuggage = findViewById(R.id.btnLocateLuggage);
        btnAiAssistant = findViewById(R.id.btnAiAssistant);

        // زر Explore → يفتح AR Activity (Activity 6)
        btnExplore.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, MainActivity6.class);
            startActivity(i);
        });

        // زر الشنطة → يفتح شاشة اختيار الملاحة (MainActivity4)
        btnLocateLuggage.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, MainActivity4.class);
            startActivity(i);
        });

        // زر Leaderboard → يفتح شاشة الليدربورد (MainActivity5)
        btnLeaderboard.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, MainActivity5.class);
            startActivity(i);
        });

        // ❤️ زر الـWishlist → يفتح الصفحة 9
        btnWishlist.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, MainActivity9.class);
            startActivity(i);
        });

        btnAiAssistant.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, MainActivity10.class);
            startActivity(i);
        });
    }
}