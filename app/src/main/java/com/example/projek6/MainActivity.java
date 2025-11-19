package com.example.projek6;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

public class MainActivity extends AppCompatActivity {

    EditText inputNumber;
    Button btnAlert;
    Spinner spinnerCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi View
        inputNumber = findViewById(R.id.inputNumber);
        btnAlert = findViewById(R.id.btnAlert);
        spinnerCategory = findViewById(R.id.spinnerCategory);

        // Adapter untuk Spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.category_list,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        // Event tombol Alert
        btnAlert.setOnClickListener(v -> {
            String number = inputNumber.getText().toString().trim();
            String category = spinnerCategory.getSelectedItem().toString();

            // Jika kolom kosong
            if (number.isEmpty()) {
                inputNumber.setError("Harap masukkan nomor!");
                return;
            }

            // Pesan Alert dinamis
            String message = "No Telp " + category + " anda: " + number +
                    ".\nKlik OK jika sudah benar, atau Cancel jika salah.";

            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Alert");
            builder.setMessage(message);
            builder.setPositiveButton("OK", (dialog, which) -> {});
            builder.setNegativeButton("Cancel", (dialog, which) -> {});
            builder.show();
        });
    }
}
