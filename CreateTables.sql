

USE railway_system;


CREATE TABLE Passenger (
    passenger_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    gender VARCHAR(10),
    email VARCHAR(100),
    phone VARCHAR(15),
    username VARCHAR(50) UNIQUE,
    password VARCHAR(50)
);

CREATE TABLE Train (
    train_id INT AUTO_INCREMENT PRIMARY KEY,
    train_name VARCHAR(100),
    source_station VARCHAR(100),
    destination_station VARCHAR(100),
    departure_time TIME,
    arrival_time TIME,
    total_seats INT,
    available_seats INT,
    train_type VARCHAR(50)
);

CREATE TABLE Booking (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    pnr_number VARCHAR(20) UNIQUE,
    passenger_id INT,
    train_id INT,
    journey_date DATE,
    class_type VARCHAR(20),
    seats_booked INT,
    total_amount DECIMAL(10,2),
    booking_status VARCHAR(20),
    payment_method VARCHAR(20),
    payment_status VARCHAR(20),
    FOREIGN KEY (passenger_id) REFERENCES Passenger(passenger_id),
    FOREIGN KEY (train_id) REFERENCES Train(train_id)
);


CREATE TABLE Admin (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50)
);