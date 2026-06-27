package com.uitm.smartsportvenuefinder;

public class Booking {
    public String bookingId, userId, venueId, venueName, bookingDate, bookingTime, status;

    public Booking() {}

    public Booking(String bookingId, String userId, String venueId, String venueName, String bookingDate, String bookingTime, String status) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.venueId = venueId;
        this.venueName = venueName;
        this.bookingDate = bookingDate;
        this.bookingTime = bookingTime;
        this.status = status;
    }
}