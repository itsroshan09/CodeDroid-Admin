package com.dailylife.codedroidadmin;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class users extends AppCompatActivity {


    Button btn1, btn2, btn3, btn4;
    FragmentManager fmg;
    FragmentTransaction fmt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_users);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);


        fmg = getSupportFragmentManager();


        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fmt = fmg.beginTransaction();
                fmt.replace(R.id.frame, new allusers());
                fmt.commit();
                btn1.setBackgroundColor(Color.rgb(1, 169, 244));
                btn2.setBackgroundColor(Color.rgb(103, 80, 164));
                btn3.setBackgroundColor(Color.rgb(103, 80, 164));
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fmt = fmg.beginTransaction();
                fmt.replace(R.id.frame, new login());
                fmt.commit();
                btn2.setBackgroundColor(Color.rgb(1, 169, 244));
                btn1.setBackgroundColor(Color.rgb(103, 80, 164));
                btn3.setBackgroundColor(Color.rgb(103, 80, 164));
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fmt = fmg.beginTransaction();
                fmt.replace(R.id.frame, new message());
                fmt.commit();
                btn3.setBackgroundColor(Color.rgb(1, 169, 244));
                btn2.setBackgroundColor(Color.rgb(103, 80, 164));
                btn1.setBackgroundColor(Color.rgb(103, 80, 164));
            }
        });


        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fmt = fmg.beginTransaction();
                fmt.replace(R.id.frame, new search());
                fmt.commit();
                btn4.setBackgroundColor(Color.rgb(1, 169, 244));
                btn2.setBackgroundColor(Color.rgb(103, 80, 164));
                btn2.setBackgroundColor(Color.rgb(103, 80, 164));
                btn3.setBackgroundColor(Color.rgb(103, 80, 164));
            }
        });


    }
}