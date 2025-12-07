module com.example.lab11 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.lab11 to javafx.fxml;
   // exports com.example.lab11;
    exports com.example.lab11.AirlineReservationSystem;
    opens com.example.lab11.AirlineReservationSystem to javafx.fxml;
    exports com.example.lab11.AirlineReservationSystem.com.example.lab11.AirlineReservationSystem;
    opens com.example.lab11.AirlineReservationSystem.com.example.lab11.AirlineReservationSystem to javafx.fxml;
    exports com.example.lab11.AirlineReservationSystem.Flight;
    opens com.example.lab11.AirlineReservationSystem.Flight to javafx.fxml;
}