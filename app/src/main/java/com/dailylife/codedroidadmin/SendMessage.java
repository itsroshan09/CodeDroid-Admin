package com.dailylife.codedroidadmin;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

public class SendMessage extends AppCompatActivity {

    Intent in;
    Button send;
    EditText et1, et2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_message);


        if (ActivityCompat.checkSelfPermission(getApplicationContext(), Manifest.permission.SEND_SMS) == PackageManager.PERMISSION_DENIED) {
            requestPermissions(new String[]{Manifest.permission.SEND_SMS}, 101);
        }
        in = getIntent();
        et1 = findViewById(R.id.numberet);
        et2 = findViewById(R.id.message);
        send = findViewById(R.id.send);

        String number = in.getStringExtra("mobile");
        String name = in.getStringExtra("name");
        String query = in.getStringExtra("message");

        TextView tv = findViewById(R.id.tv);
        tv.setText("Reason: " + query.toString());
        et1.setText(number);
        et2.setText("Dear " + name + ",\n Hello I am from CodeDroid");


        send.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (et1.getText().toString().length() == 10) {
                    SmsManager smg = SmsManager.getDefault();
                    smg.sendTextMessage(et1.getText().toString(), null, et2.getText().toString(), null, null);
                    Toast.makeText(getApplicationContext(), "Reply Sent", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(getApplicationContext(), "Invalid Contact", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}