package com.example.lab11.AirlineReservationSystem.Manager;
import com.example.lab11.AirlineReservationSystem.Flight.Flight;

import java.text.ParseException;
import java.util.List;

public interface ManagerAccessories {
    public boolean validatePassword(String password);
    public void addFlight(List<Flight> flights, String flightId, String origin, String destination,
                          boolean isInternational, int totalSeats, double baseFare, String date) throws ParseException;
}
