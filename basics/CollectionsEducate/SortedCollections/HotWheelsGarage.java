package org.example;

public class HotWheelsGarage implements Comparable<HotWheelsGarage>{
    private String model;
    private int year;
    private String nameCollection;

    public HotWheelsGarage(String model, int year, String nameCollection){
        this.model = model;
        this.year = year;
        this.nameCollection = nameCollection;
    }

    public String getModel(){
        return model;
    }

    public void setModel(String model){
        this.model = model;
    }

    public int getYear(){
        return year;
    }

    public void setYear(int year){
        this.year = year;
    }

    public String getNameCollection(){
        return nameCollection;
    }

    public void setNameCollection(String nameCollection){
        this.nameCollection = nameCollection;
    }
//        сортировка моделей в гараже по году.
//        @Override
//        public int compareTo(HotWheelsGarage car){
//            if(year == car.getYear()){
//                return 0;
//            }
//
//            if(year < car.getYear()){
//                return -1;
//            }
//            return 1;

//        сортировка моделей по названию модели в алфавитном порядке.
//        @Override
//        public int compareTo(HotWheelsGarage car){
//            return model.compareTo(car.getModel());
//        }


    //        сортировка моделей по названию коллекции в алфавитном порядке.
    @Override
    public int compareTo(HotWheelsGarage car){
        return nameCollection.compareTo(car.getNameCollection());
    }

}
