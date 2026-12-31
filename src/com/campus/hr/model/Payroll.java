package com.campus.hr.model;

public class Payroll {
    private Employee[] staff = new Employee[10];
    private int count = 0;

    public boolean hire(Employee e)   // store e; false when full
    {
        if(count < 10){
            staff[count] = e;
            count++;
            return true;
        }
        return false;
        
    }
    public int getCount()
    {
        return count;
    }
    public double totalPay()          // sum of monthlyPay() of the first count employees
    {   
        double sum = 0.0;
        for(int i = 0;i<count;i++){
            sum = sum+ staff[i].monthlyPay();
        }
        return sum;
    }
    public void printAll()            // one line each: e + " : " + e.monthlyPay()
    {   
        for(int i = 0;i<count;i++){
            System.out.println(staff[i]+" : "+staff[i].monthlyPay());    
        }
        
    }

}