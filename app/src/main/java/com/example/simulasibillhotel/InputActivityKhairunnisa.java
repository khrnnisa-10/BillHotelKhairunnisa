package com.example.simulasibillhotel;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class InputActivityKhairunnisa extends Activity {

    EditText etNama, etLama, etBiaya;
    Spinner spKamar;
    Button btnHitung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_khairunnisa);

        etNama = findViewById(R.id.etNama);
        etLama = findViewById(R.id.etLama);
        etBiaya = findViewById(R.id.etBiaya);
        spKamar = findViewById(R.id.spKamar);
        btnHitung = findViewById(R.id.btnHitung);

        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hitung();
            }
        });
    }

    private void hitung() {
        String nama = etNama.getText().toString().trim();
        String lamaStr = etLama.getText().toString().trim();
        String biayaStr = etBiaya.getText().toString().trim();

        if (nama.isEmpty()) {
            Toast.makeText(this, "Nama tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            etNama.requestFocus();
            return;
        }

        if (lamaStr.isEmpty()) {
            Toast.makeText(this, "Lama menginap tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            etLama.requestFocus();
            return;
        }

        if (biayaStr.isEmpty()) {
            Toast.makeText(this, "Biaya lainnya tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            etBiaya.requestFocus();
            return;
        }

        if (spKamar.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Pilih tipe kamar terlebih dahulu!", Toast.LENGTH_SHORT).show();
            return;
        }

        int lama = Integer.parseInt(lamaStr);
        int biaya = Integer.parseInt(biayaStr);

        int tarif = 0;
        String jenisKamar = spKamar.getSelectedItem().toString();

        if (spKamar.getSelectedItemPosition() == 1) {
            tarif = 300000;
        } else if (spKamar.getSelectedItemPosition() == 2) {
            tarif = 500000;
        } else if (spKamar.getSelectedItemPosition() == 3) {
            tarif = 800000;
        }

        int total = (tarif * lama) + biaya;

        Intent intent = new Intent(InputActivityKhairunnisa.this, HasilActivityKhairunnisa.class);
        intent.putExtra("hasil",
                "Nama Tamu: " + nama +
                        "\nJenis Kamar: " + jenisKamar +
                        "\nTarif per Malam: Rp " + String.format("%,d", tarif) +
                        "\nLama Menginap: " + lama + " malam" +
                        "\nBiaya Lainnya: Rp " + String.format("%,d", biaya) +
                        "\n\n================================" +
                        "\nTOTAL BAYAR: Rp " + String.format("%,d", total));
        startActivity(intent);
    }
}