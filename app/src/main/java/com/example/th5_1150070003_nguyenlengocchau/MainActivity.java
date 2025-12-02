package com.example.th5_1150070003_nguyenlengocchau;  // đổi theo package thực tế của em

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String SAVE_PREF = "USER";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Mở màn hình login mặc định
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, new M000LoginFragment())
                .commit();
    }

    public void gotoLoginScreen() {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, new M000LoginFragment())
                .commit();
    }

    public void gotoRegisterScreen() {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, new M001RegisterFragment())
                .addToBackStack(null)
                .commit();
    }

    public void gotoHomeScreen() {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.main_container, new M002HomeFragment())
                .addToBackStack(null)
                .commit();
    }
}
