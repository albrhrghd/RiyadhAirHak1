package com.example.lastprojetriyadh;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;


public class MainActivity2 extends AppCompatActivity {
    TextView txtTitle, txtStepCounter, txtStepInstruction;

    String[] steps = {
            "➡️ Follow the wheelchair signs for 30 meters.",
            "⬇️ Use the elevator to go to Level -1.",
            "➡️ Turn right after exiting the elevator.",
            "⬆️ Follow the 'Accessible Baggage Claim' signs."
    };

    int currentIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        txtTitle = findViewById(R.id.txtTitle);
        txtStepCounter = findViewById(R.id.txtStepCounter);
        txtStepInstruction = findViewById(R.id.txtStepInstruction);

        updateStepUI();
    }

    public void nextStep(View view) {
        if (currentIndex < steps.length - 1) {
            currentIndex++;
            updateStepUI();
        } else {
            txtStepCounter.setText("Done");
            txtStepInstruction.setText("✅ You have arrived at the accessible baggage claim.");
        }
    }

    public void openMaps(View view) {
        Uri gmmIntentUri = Uri.parse("google.navigation:q=24.9577984,46.7200182&mode=w");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            Uri webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=24.9577984,46.7200182");
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, webUri);
            startActivity(browserIntent);
        }
    }

    private void updateStepUI() {
        txtStepCounter.setText("Step " + (currentIndex + 1) + " of " + steps.length);
        txtStepInstruction.setText(steps[currentIndex]);
    }
}