package org.example.Sorteds;

import java.util.Comparator;

public class SortByYear implements Comparator<HotWheelsGarage2> {
    @Override
    public int compare(HotWheelsGarage2 car1, HotWheelsGarage2 car2){
        if(car1.getYear() < car2.getYear()){
            return -1;
        }
        if(car1.getYear() == car2.getYear()) {
            return 0;
        }
        return 1;
    }
}
