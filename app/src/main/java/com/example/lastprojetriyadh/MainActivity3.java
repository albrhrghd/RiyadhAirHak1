package com.example.lastprojetriyadh;


import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;


public class MainActivity3 extends AppCompatActivity {

    TextView txtTitle, txtStepCounter, txtInstruction;
    Button btnNext;

    String[] steps = {
            "➡️ Walk straight for 200 meters toward the main hall.",
            "⬇️ Take the escalator down to the baggage level.",
            "➡️ Follow the signs for 'Baggage Claim'."
    };

    int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        txtTitle = findViewById(R.id.txtNormalTitle);
        txtStepCounter = findViewById(R.id.txtNormalStepCounter);
        txtInstruction = findViewById(R.id.txtNormalInstruction);
        btnNext = findViewById(R.id.btnNormalNext);

        updateUI();
    }

    public void nextNormalStep(View view) {
        if (index < steps.length - 1) {
            index++;
            updateUI();
        } else {
            txtStepCounter.setText("Done");
            txtInstruction.setText("🎉 You have reached the baggage claim area.");
            btnNext.setEnabled(false);
            btnNext.setText("Completed");
        }
    }

    public void openNormalMap(View view) {
        Uri gmmIntentUri = Uri.parse("google.navigation:q=24.9577984,46.7200182&mode=w");
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        if (mapIntent.resolveActivity(getPackageManager()) != null) {
            startActivity(mapIntent);
        } else {
            Uri webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=24.9577984,46.7200182");
            startActivity(new Intent(Intent.ACTION_VIEW, webUri));
        }
    }

    private void updateUI() {
        txtStepCounter.setText("Step " + (index + 1) + " of " + steps.length);
        txtInstruction.setText(steps[index]);
    }
}