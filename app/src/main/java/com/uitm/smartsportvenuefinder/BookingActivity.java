package com.uitm.smartsportvenuefinder;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class BookingActivity extends AppCompatActivity {

    EditText etDate, etTime;
    Button btnConfirmBooking;
    DatabaseReference mDatabase;
    String venueId, venueName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        mDatabase = FirebaseDatabase.getInstance().getReference();

        etDate = (EditText) findViewById(R.id.etDate);
        etTime = (EditText) findViewById(R.id.etTime);
        btnConfirmBooking = (Button) findViewById(R.id.btnConfirmBooking);

        venueId = getIntent().getStringExtra("venueId");
        venueName = getIntent().getStringExtra("venueName");

        btnConfirmBooking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String date = etDate.getText().toString().trim();
                String time = etTime.getText().toString().trim();

                if (date.isEmpty() || time.isEmpty()) {
                    Toast.makeText(BookingActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
                String bookingId = mDatabase.child("bookings").push().getKey();

                Booking booking = new Booking(bookingId, userId, venueId, venueName, date, time, "Pending");
                mDatabase.child("bookings").child(bookingId).setValue(booking)
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                Toast.makeText(BookingActivity.this, "Booking confirmed!", Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                Toast.makeText(BookingActivity.this, "Booking failed!", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });
    }
}