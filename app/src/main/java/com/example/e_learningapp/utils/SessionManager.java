package com.example.e_learningapp.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.e_learningapp.models.User;
import com.google.gson.Gson;

public class SessionManager {
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    Context context;

    private static final String PREF_NAME = "ELearningAppSession";
    private static final String IS_LOGGED_IN = "isLoggedIn";
    private static final String USER_DATA = "userData";

    public SessionManager(Context context) {
        this.context = context;
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void createLoginSession(User user) {
        editor.putBoolean(IS_LOGGED_IN, true);
        Gson gson = new Gson();
        String userJson = gson.toJson(user);
        editor.putString(USER_DATA, userJson);
        editor.commit();
    }

    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(IS_LOGGED_IN, false);
    }

    public User getUserDetails() {
        Gson gson = new Gson();
        String userJson = sharedPreferences.getString(USER_DATA, "");
        if (userJson.isEmpty()) {
            return null;
        }
        return gson.fromJson(userJson, User.class);
    }

    public void logoutUser() {
        editor.clear();
        editor.commit();
    }
}
