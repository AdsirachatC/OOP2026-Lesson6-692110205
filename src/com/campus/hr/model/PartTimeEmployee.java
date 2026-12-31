package com.campus.hr.model;

public class PartTimeEmployee extends Employee {

    private final int hours;
    private final double hourlyRate;

    public PartTimeEmployee(String id, String name, int hours, double hourlyRate){
        super(id, name, 0);
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }
    public double getHourlyRate(){
        return hourlyRate;
    }
    public int getHours(){
        return hours;
    }

    @Override
    public double monthlyPay() {
        return hours * hourlyRate;
    }
    @Override
    public String getRole(){
        return "Part-time";
    }

    @Override
    public String toString(){
        return super.toString() + " ("+this.getRole()+", "+hours+" h)";
    }
}