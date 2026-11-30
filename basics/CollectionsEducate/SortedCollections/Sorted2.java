package org.example.Sorteds;

import java.util.*;

public class Sorted2 {
    public void main(String[] args){
        int nums = 2;
      
        List<HotWheelsGarage2> Garage = new ArrayList<HotWheelsGarage2>();

        Garage.add(new HotWheelsGarage2("Nissan skyline 2000 GT-R", 2000, "HW J-IMPORTS IMPORTATIONS JAPONAISES"));
        Garage.add(new HotWheelsGarage2("Datsun 240Z", 1971, "THEN AND NOW"));
        Garage.add(new HotWheelsGarage2("Porsche carrera", 1996, "THEN AND NOW"));
        Garage.add(new HotWheelsGarage2("Toyota prius custom / perspnnalise", 2023, "HW J-IMPORTS IMPORTATIONS JAPONAISES"));
        Garage.add(new HotWheelsGarage2("Mazda RX-7", 1987, "HW J-IMPORTS IMPORTATIONS JAPONAISES"));
        Garage.add(new HotWheelsGarage2("Toyota GR supra", 2020, "THEN AND NOW"));
        Garage.add(new HotWheelsGarage2("McLAREN W1", 2025, "EXOTICARS"));
        Garage.add(new HotWheelsGarage2("Toyota supra", 1994, "TOONED"));
        Garage.add(new HotWheelsGarage2("Pagani zonda cinque", 2008, "EXOTICARS"));
        Garage.add(new HotWheelsGarage2("Mercedes-benz a-class", 2019, "COMPACT KINGS"));
        Garage.add(new HotWheelsGarage2("Ferrari sf90 stradale", 2019, "FERRARI"));
        Garage.add(new HotWheelsGarage2("AllFormula1", 2025, "TRACK ACES"));

        if (nums == 0) {
            Collections.sort(Garage, new SortByYear());
        }
        else if(nums == 1) {
            Collections.sort(Garage, new SortByModel());
        }
        else {
            Collections.sort(Garage, new SortByNameCollection());
        }

        int count = 1;

        for(HotWheelsGarage2 car: Garage){
            System.out.print(count);
            System.out.print(". " + car.getModel() + "-");
            System.out.print(car.getYear());
            System.out.print(" | " + car.getNameCollection());
            System.out.println(" \n ");
            count++;
        }
    }
}
