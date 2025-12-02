package com.example.th5_1150070003_nguyenlengocchau;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

public class M002HomeFragment extends Fragment {

    private TextView tvWelcome;
    private Context mContext;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mContext = context;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.m002_frg_home, container, false);
        initViews(view);
        loadUserInfo();
        return view;
    }

    private void initViews(View v) {
        tvWelcome = v.findViewById(R.id.tv_welcome);
        v.findViewById(R.id.btn_logout).setOnClickListener(v1 -> logout());
    }

    private void loadUserInfo() {
        SharedPreferences pref = mContext.getSharedPreferences("USER", Context.MODE_PRIVATE);
        String email = pref.getString("email", "Unknown");

        tvWelcome.setText("Xin chào, " + email + " 👋");
    }

    private void logout() {
        SharedPreferences pref = mContext.getSharedPreferences("USER", Context.MODE_PRIVATE);
        pref.edit().clear().apply();

        Toast.makeText(mContext, "Đăng xuất thành công!", Toast.LENGTH_SHORT).show();

        if (mContext instanceof MainActivity) {
            ((MainActivity) mContext).gotoLoginScreen();
        }
    }
}
