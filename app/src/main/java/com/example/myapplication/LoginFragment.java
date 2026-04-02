package com.example.myapplication;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

public class LoginFragment extends Fragment {

    private EditText edtLoginEmail, edtLoginPassword;
    private Button btnSignIn;
    private TextView tvGoRegister, tvForgotPassword;

    public LoginFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        edtLoginEmail = view.findViewById(R.id.edtLoginEmail);
        edtLoginPassword = view.findViewById(R.id.edtLoginPassword);
        btnSignIn = view.findViewById(R.id.btnSignIn);
        tvGoRegister = view.findViewById(R.id.tvGoRegister);
        tvForgotPassword = view.findViewById(R.id.tvForgotPassword);

        btnSignIn.setOnClickListener(v -> {
            String email = edtLoginEmail.getText().toString().trim();
            String password = edtLoginPassword.getText().toString().trim();

            if (TextUtils.isEmpty(email)) {
                edtLoginEmail.setError("Vui lòng nhập email");
                edtLoginEmail.requestFocus();
                return;
            }

            if (TextUtils.isEmpty(password)) {
                edtLoginPassword.setError("Vui lòng nhập mật khẩu");
                edtLoginPassword.requestFocus();
                return;
            }

            Toast.makeText(requireContext(), "Đăng nhập thành công", Toast.LENGTH_SHORT).show();

            Navigation.findNavController(view)
                    .navigate(R.id.action_login_to_profile);
        });

        tvForgotPassword.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Chức năng quên mật khẩu", Toast.LENGTH_SHORT).show()
        );

        tvGoRegister.setOnClickListener(v ->
                Navigation.findNavController(view)
                        .navigate(R.id.action_login_to_register)
        );
    }
}