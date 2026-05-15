package model;

import java.util.Date;

public class Booking {
    public int id, passengerId, trainId, seats;
    public String pnr, classType, status, paymentMethod, paymentStatus;
    public double totalAmount;
    public Date journeyDate;

    public Booking() {}
    public Booking(int id, String pnr, int passengerId, int trainId, Date journeyDate,
                   String classType, int seats, double totalAmount,
                   String status, String paymentMethod, String paymentStatus) {
        this.id = id; this.pnr = pnr; this.passengerId = passengerId; this.trainId = trainId;
        this.journeyDate = journeyDate; this.classType = classType; this.seats = seats;
        this.totalAmount = totalAmount; this.status = status; this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }
}

