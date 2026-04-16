package br.edu.ifsuldeminas.mch.pdm.login;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import br.edu.ifsuldeminas.mch.pdm.helloworld.R;

public class WelcomeActivity extends AppCompatActivity {

    private Button btnTake, btnFinish;
    private ImageView imageView;
    private Bitmap photo;

    private ActivityResultLauncher<Void> cameraLauncher;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_welcome);

        btnTake = findViewById(R.id.buttonTakePictureId);
        btnFinish = findViewById(R.id.buttonFinishId);
        imageView = findViewById(R.id.imageViewPictureId);

        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.TakePicturePreview(),
                bitmap -> {
                    photo = bitmap;
                    imageView.setImageBitmap(bitmap);
                });

        btnTake.setOnClickListener(v -> cameraLauncher.launch(null));

        btnFinish.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.putExtra("photo", photo);
            setResult(Activity.RESULT_OK, intent);
            finish();
        });
    }
}