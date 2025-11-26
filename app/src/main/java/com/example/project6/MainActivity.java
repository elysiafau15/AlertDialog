package com.example.project6;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Spinner spinnerType;
    Button btnAlert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPhone = findViewById(R.id.etPhone);
        spinnerType = findViewById(R.id.spinnerType);
        btnAlert = findViewById(R.id.btnAlert);

        // Isi spinner dengan pilihan jenis nomor
        String[] types = {"School", "Home", "Office", "Mobile", "Emergency"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, types);
        spinnerType.setAdapter(adapter);

        btnAlert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String phone = etPhone.getText().toString();
                String type = spinnerType.getSelectedItem().toString();

                // Membuat alert dialog
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                builder.setTitle("Cek Nomor Anda");
                builder.setMessage("Nomor telepon (" + type + ") adalah: " + phone +
                        "\nKlik 'Ok' jika benar, atau klik 'Cancel' jika salah.");

                builder.setPositiveButton("Ok", null);
                builder.setNegativeButton("Cancel", null);

                builder.show();
            }
        });
    }
}
