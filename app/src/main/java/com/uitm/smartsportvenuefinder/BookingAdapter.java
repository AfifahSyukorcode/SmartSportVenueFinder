package com.uitm.smartsportvenuefinder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;

public class BookingAdapter extends BaseAdapter {

    Context context;
    ArrayList<Booking> bookingList;

    public BookingAdapter(Context context, ArrayList<Booking> bookingList) {
        this.context = context;
        this.bookingList = bookingList;
    }

    @Override
    public int getCount() { return bookingList.size(); }

    @Override
    public Object getItem(int position) { return bookingList.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        }
        Booking booking = bookingList.get(position);

        TextView tvVenueName = (TextView) convertView.findViewById(R.id.tvVenueName);
        TextView tvDate = (TextView) convertView.findViewById(R.id.tvDate);
        TextView tvTime = (TextView) convertView.findViewById(R.id.tvTime);
        TextView tvStatus = (TextView) convertView.findViewById(R.id.tvStatus);

        tvVenueName.setText(booking.venueName);
        tvDate.setText("Date: " + booking.bookingDate);
        tvTime.setText("Time: " + booking.bookingTime);
        tvStatus.setText("Status: " + booking.status);

        return convertView;
    }
}