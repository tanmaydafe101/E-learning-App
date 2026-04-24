package com.example.e_learningapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import com.example.e_learningapp.network.ApiClient;
import com.example.e_learningapp.network.ApiService;
import com.google.gson.JsonObject;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etDob, etUserId, etPassword, etConfirmPassword;
    Button btnRegister, btnLogin;
    String userRole = "Student";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etDob = findViewById(R.id.etDob);
        etUserId = findViewById(R.id.etUserId);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnRegister = findViewById(R.id.btnRegister);
        btnLogin = findViewById(R.id.btnLogin);

        if(getIntent().hasExtra("USER_ROLE")){
            userRole = getIntent().getStringExtra("USER_ROLE");
        }

        // Register Button
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String name = etName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                String dob = etDob.getText().toString().trim();
                String userId = etUserId.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                String confirmPassword = etConfirmPassword.getText().toString().trim();

                if (TextUtils.isEmpty(name)) { etName.setError("Enter Name"); etName.requestFocus(); }
                else if (TextUtils.isEmpty(email)) { etEmail.setError("Enter Email"); etEmail.requestFocus(); }
                else if (TextUtils.isEmpty(phone)) { etPhone.setError("Enter Phone"); etPhone.requestFocus(); }
                else if (TextUtils.isEmpty(dob)) { etDob.setError("Enter DOB"); etDob.requestFocus(); }
                else if (TextUtils.isEmpty(userId)) { etUserId.setError("Enter User ID"); etUserId.requestFocus(); }
                else if (TextUtils.isEmpty(password)) { etPassword.setError("Enter Password"); etPassword.requestFocus(); }
                else if (TextUtils.isEmpty(confirmPassword)) { etConfirmPassword.setError("Confirm Password"); etConfirmPassword.requestFocus(); }
                else if (!password.equals(confirmPassword)) {
                    etConfirmPassword.setError("Password does not match");
                    etConfirmPassword.requestFocus();
                } else {
                    sendOtp(name, email, phone, dob, userId, password, userRole);
                }
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                intent.putExtra("USER_ROLE", userRole);
                startActivity(intent);
                finish();
            }
        });
    }

    private void sendOtp(String name, String email, String phone, String dob, String userId, String password, String role) {
        btnRegister.setEnabled(false);
        Toast.makeText(this, "Sending OTP...", Toast.LENGTH_SHORT).show();
        
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<JsonObject> call = apiService.sendOtp(email);
        
        call.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                btnRegister.setEnabled(true);
                if (response.isSuccessful() && response.body() != null) {
                    String status = response.body().get("status").getAsString();
                    if ("success".equals(status)) {
                        String hash = response.body().get("hash").getAsString();
                        Intent intent = new Intent(RegisterActivity.this, VerifyOtpActivity.class);
                        intent.putExtra("HASH", hash);
                        intent.putExtra("EMAIL", email);
                        intent.putExtra("NAME", name);
                        intent.putExtra("PHONE", phone);
                        intent.putExtra("DOB", dob);
                        intent.putExtra("USER_ID", userId);
                        intent.putExtra("PASSWORD", password);
                        intent.putExtra("ROLE", role);
                        startActivity(intent);
                    } else {
                        Toast.makeText(RegisterActivity.this, response.body().get("message").getAsString(), Toast.LENGTH_LONG).show();
                    }
                } else {
                    Toast.makeText(RegisterActivity.this, "Server error", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                btnRegister.setEnabled(true);
                Toast.makeText(RegisterActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}