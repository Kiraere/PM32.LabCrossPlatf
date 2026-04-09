package org.example.lab6;

public class TourRecord {
    private int id;
    private String clientName;
    private String tourName;
    private int durationDays;
    private double cost;
    private boolean isPaid;

    public TourRecord(int id, String clientName, String tourName, int durationDays, double cost, boolean isPaid) {
        this.id = id;
        this.clientName = clientName;
        this.tourName = tourName;
        this.durationDays = durationDays;
        this.cost = cost;
        this.isPaid = isPaid;
    }

    // Гетери (обов'язкові для того, щоб таблиця JavaFX могла витягувати дані)
    public int getId() { return id; }
    public String getClientName() { return clientName; }
    public String getTourName() { return tourName; }
    public int getDurationDays() { return durationDays; }
    public double getCost() { return cost; }
    public boolean getIsPaid() { return isPaid; }
    public String getPaidStatus() { return isPaid ? "Так" : "Ні"; }
}