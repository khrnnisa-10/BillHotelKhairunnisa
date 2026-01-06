package com.example.simulasibillhotel;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivityKhairunnisa extends Activity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main_khairunnisa);
    }

    public void simulasi(View v) {
        startActivity(new Intent(this, InputActivityKhairunnisa.class));
    }

    public void petunjuk(View v) {
        startActivity(new Intent(this, PetunjukActivityKhairunnisa.class));
    }

    public void tentang(View v) {
        startActivity(new Intent(this, TentangActivityKhairunnisa.class));
    }

    public void keluar(View v) {
        finish();
    }
}