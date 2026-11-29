package org.example;
import java.util.*;

public class Sorted {
    public void main(String[] args){
        List<HotWheelsGarage> Garage = new ArrayList<HotWheelsGarage>();

        Garage.add(new HotWheelsGarage("Nissan skyline 2000 GT-R", 2000, "HW J-IMPORTS IMPORTATIONS JAPONAISES"));
        Garage.add(new HotWheelsGarage("Datsun 240Z", 1971, "THEN AND NOW"));
        Garage.add(new HotWheelsGarage("Porsche carrera", 1996, "THEN AND NOW"));
        Garage.add(new HotWheelsGarage("Toyota prius custom / perspnnalise", 2023, "HW J-IMPORTS IMPORTATIONS JAPONAISES"));
        Garage.add(new HotWheelsGarage("Mazda RX-7", 1987, "HW J-IMPORTS IMPORTATIONS JAPONAISES"));
        Garage.add(new HotWheelsGarage("Toyota GR supra", 2020, "THEN AND NOW"));
        Garage.add(new HotWheelsGarage("McLAREN W1", 2025, "EXOTICARS"));
        Garage.add(new HotWheelsGarage("Toyota supra", 1994, "TOONED"));
        Garage.add(new HotWheelsGarage("Pagani zonda cinque", 2008, "EXOTICARS"));
        Garage.add(new HotWheelsGarage("Mercedes-benz a-class", 2019, "COMPACT KINGS"));
        Garage.add(new HotWheelsGarage("Ferrari sf90 stradale", 2019, "FERRARI"));
        Garage.add(new HotWheelsGarage("AllFormula1", 2025, "TRACK ACES"));

        Collections.sort(Garage);

        int count = 1;

        for(HotWheelsGarage car: Garage){
            System.out.print(count);
            System.out.print(". " + car.getModel() + "-");
            System.out.print(car.getYear());
            System.out.print(" | " + car.getNameCollection());
            System.out.println(" \n ");
            count++;
        }
    }
}
