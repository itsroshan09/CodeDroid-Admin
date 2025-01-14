package com.dailylife.codedroidadmin;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class login_form extends AppCompatActivity {

    EditText username, password;
    Button login;
    DatabaseReference usersRef;

    int count = 0;
    ImageView eye;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_form);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);

        // Initialize Firebase database reference
        usersRef = FirebaseDatabase.getInstance().getReference().child("admin");

        // Initialize EditText, Button, and ImageView
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        login = findViewById(R.id.login);
        eye = findViewById(R.id.eye);

        eye.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                togglePasswordVisibility();
            }
        });

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String usernameInput = username.getText().toString().trim();
                String passwordInput = password.getText().toString().trim();

                if (!usernameInput.isEmpty() && !passwordInput.isEmpty()) {
                    // Query to check if the username exists in the database
                    Query query = usersRef.orderByChild("username").equalTo(usernameInput);
                    query.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(DataSnapshot dataSnapshot) {
                            if (dataSnapshot.exists()) {
                                for (DataSnapshot userSnapshot : dataSnapshot.getChildren()) {
                                    String dbPassword = userSnapshot.child("password").getValue(String.class);
                                    if (dbPassword.equals(passwordInput)) {
                                        // Username and password match, perform login
                                        Toast.makeText(getApplicationContext(), "Login successful", Toast.LENGTH_SHORT).show();
                                        // Navigate to another activity or perform any other action
                                        SharedPreferences spf = getSharedPreferences("login", MODE_PRIVATE);
                                        SharedPreferences.Editor spe = spf.edit();
                                        spe.putInt("login", 1);
                                        spe.apply();
                                        Intent intent = new Intent(getApplicationContext(), dashboard.class);
                                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Clear the activity stack
                                        startActivity(intent);
                                        return;
                                    } else {
                                        // Password does not match
                                        Toast.makeText(getApplicationContext(), "Incorrect password", Toast.LENGTH_SHORT).show();
                                        return;
                                    }
                                }
                            } else {
                                // Username not found
                                Toast.makeText(getApplicationContext(), "Username not found", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onCancelled(DatabaseError databaseError) {
                            // Error while retrieving data
                            Toast.makeText(getApplicationContext(), "Error: " + databaseError.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    // Fields are empty
                    Toast.makeText(getApplicationContext(), "Please Fill All Fields", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Toggle password visibility
    private void togglePasswordVisibility() {
        int inputType = password.getInputType();
        if (inputType == (android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD)) {
            // If password is currently hidden, show it
            password.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            eye.setImageResource(R.drawable.eye2); // Change eye icon to closed
        } else {
            // If password is currently visible, hide it
            password.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
            eye.setImageResource(R.drawable.eye1); // Change eye icon to open
        }

        // Move cursor to the end of the password field
        password.setSelection(password.getText().length());
    }
}
