package com.example.lab11.AirlineReservationSystem.Flight;

public interface FlightAccessor {
    public String getFlightId();
    public String getOrigin();
    public String getDestination();
    public boolean isInternational();
    public int getTotalSeats();
    public int getAvailableSeats();
    public double getBaseFare();
    public String getFlightDate();
}
