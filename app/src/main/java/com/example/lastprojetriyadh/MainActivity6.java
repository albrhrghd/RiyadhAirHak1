package com.example.lastprojetriyadh;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
public class MainActivity6 extends AppCompatActivity {

    private PreviewView cameraPreview;
    private FrameLayout anchorOverlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main6);

        cameraPreview = findViewById(R.id.cameraPreview);
        anchorOverlay = findViewById(R.id.anchorOverlay);

        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CAMERA},
                    1001
            );

        } else {
            startCamera();
            addFakeAnchors();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == 1001 &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            startCamera();
            addFakeAnchors();
        }
    }

    private void startCamera() {
        ProcessCameraProvider.getInstance(this).addListener(() -> {
            try {
                ProcessCameraProvider cameraProvider =
                        ProcessCameraProvider.getInstance(this).get();

                Preview preview = new Preview.Builder().build();
                preview.setSurfaceProvider(cameraPreview.getSurfaceProvider());

                cameraProvider.bindToLifecycle(
                        this,
                        new CameraSelector.Builder()
                                .requireLensFacing(CameraSelector.LENS_FACING_BACK)
                                .build(),
                        preview
                );
            } catch (Exception ignored) {}
        }, ContextCompat.getMainExecutor(this));
    }

    private void addFakeAnchors() {

        // =========================
        // 🔹 ANCHOR 1 — LONDON
        // =========================
        ImageView londonAnchor = new ImageView(this);
        londonAnchor.setImageResource(R.drawable.ic_place_marker);
        londonAnchor.setLayoutParams(new FrameLayout.LayoutParams(200, 200));

        float londonX = 300;
        float londonY = 600;

        londonAnchor.setX(londonX);
        londonAnchor.setY(londonY);
        londonAnchor.setAlpha(1f);

        londonAnchor.setOnClickListener(v -> {
            // label فوق الآيكون
            showPlaceLabel(londonX, londonY, "London");

            // ✅ هنا نستدعي Activity 7 (واجهة London Attractions)
            Intent i = new Intent(MainActivity6.this, MainActivity7.class);
            startActivity(i);
        });

        anchorOverlay.addView(londonAnchor);

        // =========================
        // 🔹 ANCHOR 2 — RIYADH (Lucky Gift)
        // =========================
        ImageView riyadhAnchor = new ImageView(this);
        riyadhAnchor.setImageResource(R.drawable.ic_place_marker);
        riyadhAnchor.setLayoutParams(new FrameLayout.LayoutParams(200, 200));

        float riyadhX = 700;
        float riyadhY = 350;

        riyadhAnchor.setX(riyadhX);
        riyadhAnchor.setY(riyadhY);
        riyadhAnchor.setAlpha(1f);

        riyadhAnchor.setOnClickListener(v -> {
            showPlaceLabel(riyadhX, riyadhY, "Riyadh");
            showLuckyGift();   // 🎁 SAFEER POINTS REWARD
        });

        anchorOverlay.addView(riyadhAnchor);
    }

    private void showPlaceLabel(float x, float y, String placeName) {

        TextView label = new TextView(this);
        label.setText(placeName);
        label.setTextColor(0xFFFFFFFF);
        label.setBackgroundColor(0xCC000000); // semi black
        label.setPadding(20, 10, 20, 10);

        FrameLayout.LayoutParams params =
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.WRAP_CONTENT,
                        FrameLayout.LayoutParams.WRAP_CONTENT
                );

        label.setLayoutParams(params);

        // Position label slightly ABOVE the icon
        label.setX(x);
        label.setY(y - 80);

        anchorOverlay.addView(label);

        // Auto-hide after 2 seconds (optional)
        label.postDelayed(() -> anchorOverlay.removeView(label), 2000);
    }

    private void showLuckyGift() {
        TextView gift = new TextView(this);
        gift.setText("🎁 Lucky Gift!\nYou earned 500 Safeer Points!");
        gift.setTextColor(0xFFFFFFFF);
        gift.setBackgroundColor(0xFF2E7D32); // Green background
        gift.setPadding(30, 20, 30, 20);
        gift.setTextSize(16f);

        FrameLayout.LayoutParams params =
                new FrameLayout.LayoutParams(
                        FrameLayout.LayoutParams.WRAP_CONTENT,
                        FrameLayout.LayoutParams.WRAP_CONTENT
                );

        gift.setLayoutParams(params);

        // Center of screen
        gift.setX(anchorOverlay.getWidth() / 2f - 250);
        gift.setY(200);

        anchorOverlay.addView(gift);

        // Auto-hide after 3 seconds
        gift.postDelayed(() -> anchorOverlay.removeView(gift), 3000);
    }
}
