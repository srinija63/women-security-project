package com.example.accidentdetectionsystem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public class ListAccidentActivity extends AppCompatActivity {

    DatabaseReference mDatabaseReference;
    ArrayList<HashMap> allClasses;
    UserSession userSession;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_accident);

        userSession = new UserSession(getApplicationContext());
        allClasses = new ArrayList<HashMap>();

        mDatabaseReference = FirebaseDatabase.getInstance().getReference().child("Accidents");

        mDatabaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {


                if (allClasses.isEmpty() == false) {
                    allClasses.clear();
                }

                for (DataSnapshot snapshot1 : snapshot.getChildren()) {
                    HashMap accident = (HashMap) snapshot1.getValue();


                    if (userSession.getLastName().toLowerCase(Locale.ROOT).equalsIgnoreCase("recentAccident")) {
                        if (userSession.getFirstName().toLowerCase(Locale.ROOT).equalsIgnoreCase("hospital")) {
                            if (accident.get("status").toString().equalsIgnoreCase("Safe") == true) {
                                allClasses.add(accident);
                            }
                        } else if (accident.get("status").toString().equalsIgnoreCase("pending")) {
                            allClasses.add(accident);
                        }
                    } else {
                        allClasses.add(accident);
                    }

                }

                RecyclerView recyclerView = findViewById(R.id.recycle_view);
                PendingAccidentAdapter itemAdapter = new PendingAccidentAdapter(allClasses, getApplicationContext(), userSession.getFirstName());
                GridLayoutManager gridLayout = new GridLayoutManager(getApplicationContext(), 1);
                recyclerView.setAdapter(itemAdapter);
                recyclerView.setLayoutManager(gridLayout);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getApplicationContext(), "Please check you internet connection Or it may be server error please try after some time !!!", Toast.LENGTH_LONG).show();
            }
        });


    }
}