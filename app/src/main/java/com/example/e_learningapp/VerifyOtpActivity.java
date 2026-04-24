package com.example.e_learningapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.e_learningapp.network.ApiClient;
import com.example.e_learningapp.network.ApiService;
import com.google.gson.JsonObject;

import java.io.Serializable;
import java.util.HashMap;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class VerifyOtpActivity extends AppCompatActivity {

    EditText etOtp;
    Button btnVerify;
    String hash, email, name, phone, dob, userId, password, role;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_otp);

        etOtp = findViewById(R.id.etOtp);
        btnVerify = findViewById(R.id.btnVerify);

        Intent intent = getIntent();
        hash = intent.getStringExtra("HASH");
        email = intent.getStringExtra("EMAIL");
        name = intent.getStringExtra("NAME");
        phone = intent.getStringExtra("PHONE");
        dob = intent.getStringExtra("DOB");
        userId = intent.getStringExtra("USER_ID");
        password = intent.getStringExtra("PASSWORD");
        role = intent.getStringExtra("ROLE");

        btnVerify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String otp = etOtp.getText().toString().trim();
                if (TextUtils.isEmpty(otp) || otp.length() < 6) {
                    etOtp.setError("Enter valid 6-digit OTP");
                    return;
                }
                verifyOtp(otp);
            }
        });
    }

    private void verifyOtp(String otp) {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<JsonObject> call = apiService.verifyOtp(otp, hash);
        
        call.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String status = response.body().get("status").getAsString();
                    if ("success".equals(status)) {
                        registerUserInDatabase();
                    } else {
                        Toast.makeText(VerifyOtpActivity.this, "Invalid OTP", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                Toast.makeText(VerifyOtpActivity.this, "Network Error", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void registerUserInDatabase() {
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        Call<JsonObject> call = apiService.registerUser(name, email, phone, dob, userId, password, role);

        call.enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String status = response.body().get("status").getAsString();
                    if ("success".equals(status)) {
                        Toast.makeText(VerifyOtpActivity.this, "Registration Successful!", Toast.LENGTH_LONG).show();
                        Intent intent = new Intent(VerifyOtpActivity.this, LoginActivity.class);
                        intent.putExtra("USER_ROLE", role);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(VerifyOtpActivity.this, response.body().get("message").getAsString(), Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                Toast.makeText(VerifyOtpActivity.this, "Network error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
