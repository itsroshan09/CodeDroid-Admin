package com.dailylife.codedroidadmin;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        SharedPreferences spf=getSharedPreferences("login",MODE_PRIVATE);


        if(spf.getInt("login",0)>0){
                    startActivity(new Intent(this,dashboard.class));
                    finish();
        }
        else{
                    startActivity(new Intent(this, login_form.class));
                    finish();
        }


    }
}