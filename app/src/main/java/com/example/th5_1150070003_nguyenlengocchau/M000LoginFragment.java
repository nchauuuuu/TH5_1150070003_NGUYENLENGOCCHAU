package com.example.th5_1150070003_nguyenlengocchau;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.th5_1150070003_nguyenlengocchau.API.ApiClient;
import com.example.th5_1150070003_nguyenlengocchau.DTO.ApiResponse;
import com.example.th5_1150070003_nguyenlengocchau.DTO.LoginRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class M000LoginFragment extends Fragment implements View.OnClickListener {

    private EditText edtEmail, edtPass;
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
        View view = inflater.inflate(R.layout.m000_frg_login, container, false);
        initViews(view);
        return view;
    }

    private void initViews(View v) {
        edtEmail = v.findViewById(R.id.edt_email);
        edtPass = v.findViewById(R.id.edt_pass);

        v.findViewById(R.id.tv_login).setOnClickListener(this);
        v.findViewById(R.id.tv_register).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        v.startAnimation(AnimationUtils.loadAnimation(
                mContext, androidx.appcompat.R.anim.abc_fade_in));

        int id = v.getId();
        if (id == R.id.tv_login) {
            login(
                    edtEmail.getText().toString().trim(),
                    edtPass.getText().toString().trim()
            );
        } else if (id == R.id.tv_register) {
            gotoRegisterScreen();
        }
    }

    private void gotoRegisterScreen() {
        if (mContext instanceof MainActivity) {
            ((MainActivity) mContext).gotoRegisterScreen();
        }
    }

    // =================== LOGIN ===================
    private void login(String email, String pass) {
        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(pass)) {
            Toast.makeText(mContext,
                    "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
            return;
        }

        callApiLogin(email, pass);
    }

    // ============== GỌI API LOGIN =================
    private void callApiLogin(String email, String pass) {

        LoginRequest request = new LoginRequest(email, pass);

        ApiClient.getApiService()
                .login(request)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(Call<ApiResponse> call,
                                           Response<ApiResponse> response) {

                        if (!response.isSuccessful() || response.body() == null) {
                            Toast.makeText(mContext,
                                    "Sai email hoặc mật khẩu!", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        ApiResponse res = response.body();
                        Toast.makeText(mContext,
                                res.getMessage(),
                                Toast.LENGTH_SHORT).show();

                        saveUser(email);

                        gotoHomeScreen();
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        Toast.makeText(mContext,
                                "Không thể kết nối server: " + t.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    // Lưu email để giữ trạng thái đăng nhập
    private void saveUser(String email) {
        SharedPreferences pref = mContext.getSharedPreferences("USER", Context.MODE_PRIVATE);
        pref.edit().putString("email", email).apply();
    }

    // Chuyển sang màn hình chính
    private void gotoHomeScreen() {
        if (mContext instanceof MainActivity) {
            ((MainActivity) mContext).gotoHomeScreen();
        }
    }
}
