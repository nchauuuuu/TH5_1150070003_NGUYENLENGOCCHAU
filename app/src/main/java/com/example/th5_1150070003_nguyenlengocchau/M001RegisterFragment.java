package com.example.th5_1150070003_nguyenlengocchau;

import android.content.Context;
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
import com.example.th5_1150070003_nguyenlengocchau.DTO.RegisterRequest;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class M001RegisterFragment extends Fragment implements View.OnClickListener {

    private EditText edtEmail, edtPass, edtRePass;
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
        View view = inflater.inflate(R.layout.m001_frg_register, container, false);
        initViews(view);
        return view;
    }

    private void initViews(View v) {
        edtEmail = v.findViewById(R.id.edt_email);
        edtPass = v.findViewById(R.id.edt_pass);
        edtRePass = v.findViewById(R.id.edt_re_pass);

        v.findViewById(R.id.tv_register).setOnClickListener(this);
        v.findViewById(R.id.iv_back).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        v.startAnimation(AnimationUtils.loadAnimation(
                mContext, androidx.appcompat.R.anim.abc_fade_in));

        int id = v.getId();
        if (id == R.id.iv_back) {
            gotoLoginScreen();
        } else if (id == R.id.tv_register) {
            register(
                    edtEmail.getText().toString().trim(),
                    edtPass.getText().toString().trim(),
                    edtRePass.getText().toString().trim()
            );
        }
    }

    private void gotoLoginScreen() {
        if (mContext instanceof MainActivity) {
            ((MainActivity) mContext).gotoLoginScreen();
        }
    }

    // ========================== REGISTER ==========================
    private void register(String email, String pass, String rePass) {
        if (TextUtils.isEmpty(email) ||
                TextUtils.isEmpty(pass) ||
                TextUtils.isEmpty(rePass)) {

            Toast.makeText(mContext,
                    "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pass.equals(rePass)) {
            Toast.makeText(mContext,
                    "Mật khẩu nhập lại không khớp!",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        callApiRegister(email, pass);
    }

    // ================ GỌI API REGISTER ====================
    private void callApiRegister(String email, String pass) {

        RegisterRequest request = new RegisterRequest(email, pass);

        ApiClient.getApiService()
                .register(request)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(Call<ApiResponse> call,
                                           Response<ApiResponse> response) {

                        if (!response.isSuccessful() || response.body() == null) {
                            Toast.makeText(mContext,
                                    "Lỗi server hoặc email đã tồn tại!",
                                    Toast.LENGTH_SHORT).show();
                            return;
                        }

                        ApiResponse res = response.body();
                        Toast.makeText(mContext,
                                res.getMessage(),
                                Toast.LENGTH_SHORT).show();

                        gotoLoginScreen();
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        Toast.makeText(mContext,
                                "Không thể kết nối server: " + t.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}
