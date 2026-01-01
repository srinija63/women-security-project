package com.example.accidentdetectionsystem;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import java.util.Locale;

public class AdminActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ambulance);

        UserSession userSession = new UserSession(getApplicationContext());
        TextView tittle = findViewById(R.id.txtTittle);

        if (userSession.getFirstName().toLowerCase(Locale.ROOT).contains("hospital")) {
            tittle.setText("Hospital");
        } else if (userSession.getFirstName().toLowerCase(Locale.ROOT).contains("police")) {
            tittle.setText("Police");
        } else if (userSession.getFirstName().toLowerCase(Locale.ROOT).contains("ambulance")) {
            tittle.setText("Ambulance");
        }


        findViewById(R.id.recentAccident).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userSession.setLastName("recentAccident");
                startActivity(new Intent(getApplicationContext(), ListAccidentActivity.class));

            }
        });


        findViewById(R.id.allAccidents).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userSession.setLastName("allAccidents");
                startActivity(new Intent(getApplicationContext(), ListAccidentActivity.class));
            }
        });


        findViewById(R.id.logOut).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userSession.removeUser();
                startActivity(new Intent(getApplicationContext(), Login_Activity.class));
            }
        });


    }
}