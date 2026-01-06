package com.example.simulasibillhotel;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class HasilActivityKhairunnisa extends Activity {

    TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil_khairunnisa);

        tvHasil = findViewById(R.id.tvHasil);

        String hasil = getIntent().getStringExtra("hasil");

        if (hasil != null && !hasil.equals("")) {
            tvHasil.setText(hasil);
        } else {
            tvHasil.setText("Data hasil tidak tersedia");
        }
    }

    public void kembali(View v) {
        finish();
    }
}
