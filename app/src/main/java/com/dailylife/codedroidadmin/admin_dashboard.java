package com.dailylife.codedroidadmin;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class admin_dashboard extends AppCompatActivity {

    FragmentManager fmg;
    FragmentTransaction fmt;
    Button btn1, btn2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        fmg = getSupportFragmentManager();
        fmt = fmg.beginTransaction();
        fmt.replace(R.id.frame, new all_admin_users());
        fmt.commit();


        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);


        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fmt = fmg.beginTransaction();
                fmt.replace(R.id.frame, new all_admin_users());
                fmt.commit();

            }
        });


        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), signup_form.class));
            }
        });
    }
}