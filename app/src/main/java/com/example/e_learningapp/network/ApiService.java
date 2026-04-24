package com.example.e_learningapp.network;

import com.google.gson.JsonObject;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

public interface ApiService {

    @FormUrlEncoded
    @POST("register.php")
    Call<JsonObject> registerUser(
            @Field("name") String name,
            @Field("email") String email,
            @Field("phone") String phone,
            @Field("dob") String dob,
            @Field("user_id") String userId,
            @Field("password") String password,
            @Field("role") String role
    );

    @FormUrlEncoded
    @POST("login.php")
    Call<JsonObject> loginUser(
            @Field("email") String email,
            @Field("password") String password,
            @Field("role") String role
    );

    @FormUrlEncoded
    @POST("send_otp.php")
    Call<JsonObject> sendOtp(@Field("email") String email);

    @FormUrlEncoded
    @POST("verify_otp.php")
    Call<JsonObject> verifyOtp(
            @Field("otp") String otp,
            @Field("hash") String hash
    );

    @GET("get_profile.php")
    Call<JsonObject> getProfile(@Query("email") String email);

    @Multipart
    @POST("update_profile.php")
    Call<JsonObject> updateProfile(
            @Part("email") RequestBody email,
            @Part("name") RequestBody name,
            @Part("phone") RequestBody phone,
            @Part("dob") RequestBody dob,
            @Part("user_id") RequestBody userId,
            @Part MultipartBody.Part profileImage
    );

    @GET("get_videos.php")
    Call<JsonObject> getVideos();

    @Multipart
    @POST("upload_assignment.php")
    Call<JsonObject> uploadAssignment(
            @Part("teacher_id") RequestBody teacherId,
            @Part("title") RequestBody title,
            @Part("description") RequestBody description,
            @Part("deadline") RequestBody deadline,
            @Part MultipartBody.Part assignmentFile
    );

    @GET("get_assignments.php")
    Call<JsonObject> getAssignments(@Query("teacher_id") String teacherId);

    @Multipart
    @POST("submit_assignment.php")
    Call<JsonObject> submitAssignment(
            @Part("student_id") RequestBody studentId,
            @Part("assignment_id") RequestBody assignmentId,
            @Part MultipartBody.Part submissionFile
    );

    @POST("create_test.php")
    Call<JsonObject> createTest(@Body JsonObject testData);

    @GET("get_tests.php")
    Call<JsonObject> getTests(@Query("test_id") String testId);

    @POST("submit_test.php")
    Call<JsonObject> submitTest(@Body JsonObject submissionData);

    @GET("get_result.php")
    Call<JsonObject> getResult(
            @Query("student_id") String studentId,
            @Query("test_id") String testId
    );
}
