package br.edu.ifsuldeminas.mch.pdm.login;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String USER = "emerson";
    private static final String PW = "admin";

    private EditText editUser, editPw;
    private Button btnLogin, btnRegister, btnForgot;
    private ImageView imageViewPhoto;

    private ActivityResultLauncher<String> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editUser = findViewById(R.id.textInputEditTextUserId);
        editPw = findViewById(R.id.textInputEditTextPwId);

        btnLogin = findViewById(R.id.buttonLoginId);
        btnRegister = findViewById(R.id.buttonRegisterId);
        btnForgot = findViewById(R.id.buttonForgotPWId);

        imageViewPhoto = findViewById(R.id.imageViewPhoto);

        launcher = registerForActivityResult(
                new SimpleContract(),
                result -> {
                    if (result != null) {
                        imageViewPhoto.setImageBitmap(result);
                    }
                });

        btnLogin.setOnClickListener(v -> {
            if (USER.equals(editUser.getText().toString())
                    && PW.equals(editPw.getText().toString())) {
                launcher.launch(USER);
            } else {
                Toast.makeText(this, "Login inválido", Toast.LENGTH_SHORT).show();
            }
        });

        btnRegister.setOnClickListener(v ->
                Toast.makeText(this, "Cadastrar clicado", Toast.LENGTH_SHORT).show());

        btnForgot.setOnClickListener(v ->
                Toast.makeText(this, "Esqueci senha", Toast.LENGTH_SHORT).show());
    }
}