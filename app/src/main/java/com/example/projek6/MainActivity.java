package com.example.projek6;


import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;


import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;


public class MainActivity extends AppCompatActivity {
    EditText inputNumber;
    Button btnAlert;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        inputNumber = findViewById(R.id.inputNumber);
        btnAlert = findViewById(R.id.btnAlert);


        btnAlert.setOnClickListener(v -> {
            String number = inputNumber.getText().toString();
            String message = "No Telp School anda " + number + ". Klik ok jika sudah benar, atau cancel jika salah.";


            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Alert");
            builder.setMessage(message);
            builder.setPositiveButton("OK", (dialog, which) -> {
            });
            builder.setNegativeButton("Cancel", (dialog, which) -> {
            });
            builder.show();
        });
    }
}