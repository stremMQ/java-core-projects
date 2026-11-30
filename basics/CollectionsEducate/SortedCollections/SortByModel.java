package org.example.Sorteds;

import org.example.HotWheelsGarage;

import java.util.Comparator;

public class SortByModel implements Comparator<HotWheelsGarage2> {
    @Override
    public int compare(HotWheelsGarage2 car1, HotWheelsGarage2 car2){
        return car1.getModel().compareTo(car2.getModel());
    }
}
