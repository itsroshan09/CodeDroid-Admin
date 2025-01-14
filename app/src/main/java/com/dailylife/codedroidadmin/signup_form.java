package com.dailylife.codedroidadmin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class signup_form extends AppCompatActivity {

    EditText username, password;
    Button signup;
    DatabaseReference adminRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup_form);

        // Initialize Firebase database reference
        adminRef = FirebaseDatabase.getInstance().getReference().child("admin");

        // Initialize EditText and Button
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        signup = findViewById(R.id.signup);

        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String usernameInput = username.getText().toString().trim();
                String passwordInput = password.getText().toString().trim();

                if (!usernameInput.isEmpty() && !passwordInput.isEmpty()) {
                    // Generate a random key
                    String randomKey = generateRandomKey();

                    // Create a Map to store username and password
                    Map<String, Object> userData = new HashMap<>();
                    userData.put("username", usernameInput);
                    userData.put("password", passwordInput);

                    // Save user data under the random key in Firebase
                    adminRef.child(randomKey).setValue(userData);

                    Toast.makeText(getApplicationContext(), "Registration successful", Toast.LENGTH_SHORT).show();
                    // Navigate to login activity or perform any other action
                    Intent intent = new Intent(signup_form.this, MainActivity.class);
                    startActivity(intent);
                    finish(); // Close the signup activity
                } else {
                    // Username or password is empty
                    Toast.makeText(getApplicationContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Method to generate a random key
    private String generateRandomKey() {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder randomKey = new StringBuilder();
        Random rnd = new Random();
        for (int i = 0; i < 10; i++) {
            randomKey.append(characters.charAt(rnd.nextInt(characters.length())));
        }
        return randomKey.toString();
    }
}
