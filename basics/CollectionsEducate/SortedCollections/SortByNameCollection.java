package org.example.Sorteds;

import java.util.Comparator;

public class SortByNameCollection implements Comparator<HotWheelsGarage2> {
    @Override
    public int compare(HotWheelsGarage2 car1, HotWheelsGarage2 car2){
        return car1.getNameCollection().compareTo(car2.getNameCollection());
    }
}
