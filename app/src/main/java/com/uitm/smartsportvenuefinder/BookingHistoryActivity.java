package com.uitm.smartsportvenuefinder;

import android.os.Bundle;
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

public class BookingHistoryActivity extends AppCompatActivity {

    ListView lvBookings;
    DatabaseReference mDatabase;
    ArrayList<Booking> bookingList;
    BookingAdapter bookingAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_history);

        mDatabase = FirebaseDatabase.getInstance().getReference();
        lvBookings = (ListView) findViewById(R.id.lvBookings);

        bookingList = new ArrayList<>();
        bookingAdapter = new BookingAdapter(this, bookingList);
        lvBookings.setAdapter(bookingAdapter);

        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        mDatabase.child("bookings").orderByChild("userId").equalTo(userId)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(DataSnapshot snapshot) {
                        bookingList.clear();
                        for (DataSnapshot data : snapshot.getChildren()) {
                            Booking booking = data.getValue(Booking.class);
                            if (booking != null) bookingList.add(booking);
                        }
                        bookingAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onCancelled(DatabaseError error) {
                        Toast.makeText(BookingHistoryActivity.this, "Failed to load bookings", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}