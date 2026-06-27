package com.uitm.smartsportvenuefinder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView lvVenues;
    Button btnMap, btnBookingHistory, btnProfile, btnLogout, btnScan;
    DatabaseReference mDatabase;
    ArrayList<Venue> venueList;
    VenueAdapter venueAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mDatabase = FirebaseDatabase.getInstance().getReference();

        lvVenues = (ListView) findViewById(R.id.lvVenues);
        btnMap = (Button) findViewById(R.id.btnMap);
        btnBookingHistory = (Button) findViewById(R.id.btnBookingHistory);
        btnProfile = (Button) findViewById(R.id.btnProfile);
        btnLogout = (Button) findViewById(R.id.btnLogout);
        btnScan = (Button) findViewById(R.id.btnScan);

        venueList = new ArrayList<>();
        venueAdapter = new VenueAdapter(this, venueList);
        lvVenues.setAdapter(venueAdapter);

        loadVenues();

        lvVenues.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Venue selectedVenue = venueList.get(position);
                Intent intent = new Intent(MainActivity.this, VenueDetailActivity.class);
                intent.putExtra("venueId", selectedVenue.venueId);
                intent.putExtra("venueName", selectedVenue.venueName);
                intent.putExtra("sportType", selectedVenue.sportType);
                intent.putExtra("address", selectedVenue.address);
                intent.putExtra("price", selectedVenue.price);
                intent.putExtra("latitude", selectedVenue.latitude);
                intent.putExtra("longitude", selectedVenue.longitude);
                startActivity(intent);
            }
        });

        btnMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, MapActivity.class));
            }
        });

        btnBookingHistory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, BookingHistoryActivity.class));
            }
        });

        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, ProfileActivity.class));
            }
        });

        btnScan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, QRScanActivity.class));
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
                finish();
            }
        });
    }

    private void loadVenues() {
        mDatabase.child("venues").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                venueList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Venue venue = data.getValue(Venue.class);
                    if (venue != null) {
                        venue.venueId = data.getKey();
                        venueList.add(venue);
                    }
                }
                venueAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(MainActivity.this, "Failed to load venues", Toast.LENGTH_SHORT).show();
            }
        });
    }
}