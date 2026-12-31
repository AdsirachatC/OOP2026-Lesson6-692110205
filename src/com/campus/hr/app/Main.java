package com.campus.hr.app;

import com.campus.hr.model.*;
import com.campus.hr.intern.Intern;

public class Main {
    public static void main(String[] args) {
        Payroll pay = new Payroll();

        Employee e1 = new FullTimeEmployee("E01","Somchai",30000,5000);
        Employee e2 = new PartTimeEmployee("E02", "Suda", 80, 150);
        Employee e3 = new Intern("E03", "Krit", 9000, 20);

        pay.hire(e1);
        pay.hire(e2);
        pay.hire(e3);
        pay.printAll();
        System.out.println("Staff: "+pay.getCount());
        System.out.println("Total pay: "+ pay.totalPay());

        Employee x = new FullTimeEmployee("E04", "Nida", 20000, 1000);
        System.out.println("Upcast: "+x.getRole()+" "+x.monthlyPay());
    }
}