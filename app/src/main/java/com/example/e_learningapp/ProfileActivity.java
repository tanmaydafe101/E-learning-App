package com.example.e_learningapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.e_learningapp.models.User;
import com.example.e_learningapp.network.ApiClient;
import com.example.e_learningapp.network.ApiService;
import com.example.e_learningapp.utils.SessionManager;
import com.google.gson.JsonObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileActivity extends AppCompatActivity {

    EditText etName, etEmail, etPhone, etDob, etUserId;
    Button btnSave, btnLogout, btnChangeImage;
    ImageView ivProfile;
    SessionManager sessionManager;
    User currentUser;
    Uri imageUri = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        sessionManager = new SessionManager(this);
        currentUser = sessionManager.getUserDetails();

        if (currentUser == null) {
            finish();
            return;
        }

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etDob = findViewById(R.id.etDob);
        etUserId = findViewById(R.id.etUserId);
        
        btnSave = findViewById(R.id.btnSave);
        btnLogout = findViewById(R.id.btnLogout);
        btnChangeImage = findViewById(R.id.btnChangeImage);
        ivProfile = findViewById(R.id.ivProfile);

        // Pre-fill
        etEmail.setText(currentUser.getEmail());
        etName.setText(currentUser.getName());
        etPhone.setText(currentUser.getPhone());
        etDob.setText(currentUser.getDob());
        etUserId.setText(currentUser.getUserId());

        btnChangeImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, 100);
        });

        btnSave.setOnClickListener(v -> saveProfile());
        
        btnLogout.setOnClickListener(v -> {
            sessionManager.logoutUser();
            Intent intent = new Intent(ProfileActivity.this, RoleSelectionActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            ivProfile.setImageURI(imageUri);
        }
    }

    private void saveProfile() {
        String name = etName.getText().toString();
        String phone = etPhone.getText().toString();
        String dob = etDob.getText().toString();
        String userId = etUserId.getText().toString();

        RequestBody emailBody = RequestBody.create(MediaType.parse("text/plain"), currentUser.getEmail());
        RequestBody nameBody = RequestBody.create(MediaType.parse("text/plain"), name);
        RequestBody phoneBody = RequestBody.create(MediaType.parse("text/plain"), phone);
        RequestBody dobBody = RequestBody.create(MediaType.parse("text/plain"), dob);
        RequestBody userIdBody = RequestBody.create(MediaType.parse("text/plain"), userId);

        MultipartBody.Part filePart = null;
        if (imageUri != null) {
            try {
                InputStream is = getContentResolver().openInputStream(imageUri);
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                byte[] buffer = new byte[1024];
                int len;
                while ((len = is.read(buffer)) != -1) bos.write(buffer, 0, len);
                byte[] bytes = bos.toByteArray();

                RequestBody requestFile = RequestBody.create(MediaType.parse("image/*"), bytes);
                filePart = MultipartBody.Part.createFormData("profile_image", "profile.jpg", requestFile);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        ApiService api = ApiClient.getClient().create(ApiService.class);
        btnSave.setText("Saving...");
        btnSave.setEnabled(false);

        api.updateProfile(emailBody, nameBody, phoneBody, dobBody, userIdBody, filePart).enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                btnSave.setText("Save Profile");
                btnSave.setEnabled(true);
                if (response.isSuccessful() && response.body() != null) {
                    JsonObject res = response.body();
                    String status = res.get("status").getAsString();
                    if ("success".equals(status)) {
                        Toast.makeText(ProfileActivity.this, "Profile Updated", Toast.LENGTH_SHORT).show();
                        // Ideally update SessionManager here, skipped for brevity but would recreate user details
                        User updatedUser = new User(currentUser.getId(), name, currentUser.getEmail(), phone, dob, userId, currentUser.getRole(), "");
                        sessionManager.createLoginSession(updatedUser);
                    } else {
                        Toast.makeText(ProfileActivity.this, res.get("message").getAsString(), Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                btnSave.setText("Save Profile");
                btnSave.setEnabled(true);
                Toast.makeText(ProfileActivity.this, "Error connecting to server", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
