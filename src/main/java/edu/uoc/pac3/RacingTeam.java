package edu.uoc.pac3;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;

public class RacingTeam {
    public static final String CAR_ALREADY_EXISTS = "[ERROR] Car already exists in the team";
    public static final String CAR_NOT_FOUND = "[ERROR] Car not found in the team";
    public static final String CAR_NULL = "[ERROR] Car cannot be null";
    public static final String INVALID_BUDGET = "[ERROR] Budget must be at least 500000.0";
    private static final int CODE_LENGTH = 3;
    public static final String INVALID_LAST_RACE_DATE = "[ERROR] Last race date cannot be in the future";
    public static final String INVALID_NAME = "[ERROR] Name cannot be null and must be between 3 and 50 characters";
    public static final String INVALID_CODE = "[ERROR] Code must be exactly 3 uppercase English letters";
    private final int MAX_CARS;
    private static final int MAX_NAME_LENGTH = 50;
    private static final double MIN_BUDGET = 500000.0;
    private static final int MIN_NAME_LENGTH = 3;
    public static final String TEAM_FULL = "[ERROR] The racing team garage is full";

    private double budget;
    private RaceCar[] cars;
    private String code;
    private LocalDate lastRaceDate;
    private String name;
    private int numCars;

    public RacingTeam(
            String name, String code, LocalDate lastRaceDate,
            double budget, int maxCars
    ){
        setName(name);
        setCode(code);
        setLastRaceDate(lastRaceDate);
        setBudget(budget);

        //setMaxCars(maxCars);
        this.MAX_CARS = maxCars;

        this.cars = new RaceCar[MAX_CARS];
        this.numCars = 0;
    }

    public double getAverageAerodynamics(){
        if(numCars == 0)
            return 0.0;
        double toalAerodynamics = 0.0;
        for(int i=0; i<cars.length; i++){
            if(cars[i] != null)
                toalAerodynamics += cars[i].getAerodynamics();
        }

        return toalAerodynamics/numCars;
    }

    public double getBudget() {
        return budget;
    }

    private void setBudget(double budget) {
        if(budget<MIN_BUDGET)
            throw new IllegalArgumentException(INVALID_BUDGET);
        this.budget = budget;
    }

    public RaceCar[] getCars() {
        return this.cars;
    }

    /*
    private void setCars(RaceCar[] cars) {
        this.cars = cars;
    }
    */

    public String getCode() {
        return code;
    }

    private void setCode(String code) {
        if(code == null || code.length() != CODE_LENGTH || !code.matches("^[A-Z]+$"))
            throw new IllegalArgumentException(INVALID_CODE);
        this.code = code;
    }

    public long getDaysSinceLastRace(){
        if(lastRaceDate == null)
            return (long)Integer.MAX_VALUE;

        return ChronoUnit.DAYS.between(lastRaceDate, LocalDate.now());
    }

    public LocalDate getLastRaceDate(){
        return lastRaceDate;
    }

    private void setLastRaceDate(LocalDate lastRaceDate) {
        LocalDate today = LocalDate.now();
        if(lastRaceDate != null && lastRaceDate.isAfter(today))
            throw new IllegalArgumentException(INVALID_LAST_RACE_DATE);
        this.lastRaceDate = lastRaceDate;
    }

    public int getMaxCars() {
        return MAX_CARS;
    }

    /*
    private int setMaxCars(int maxCars){
        return maxCars;
    }
    */

    public String getName() {
        return name;
    }

    private void setName(String name) {
        if(name == null || name.trim().length()<MIN_NAME_LENGTH || name.trim().length()>MAX_NAME_LENGTH)
            throw new IllegalArgumentException(INVALID_NAME);
        this.name = name.trim();
    }

    public int getNumCars() {
        return numCars;
    }

    /*
    private void setNumCars(int numCars) {
        this.numCars = numCars;
    }
    */

    /*********************************************/

    public void addCar(RaceCar car){
        if(findFirstEmptySlot() == -1 || numCars == MAX_CARS)
            throw new IllegalStateException(TEAM_FULL);
        if(car == null)
            throw new NullPointerException(CAR_NULL);
        if(containsCar(car) == true)
            throw new IllegalArgumentException(CAR_ALREADY_EXISTS);

        int indexEmptySlot = findFirstEmptySlot();
        cars[indexEmptySlot] = car;
        numCars++;
    }

    public boolean containsCar(RaceCar car){
        if (car == null)
            throw new NullPointerException(CAR_NULL);

        return findCar(car) != -1;
    }

    public int findCar(RaceCar car){
        if(car == null)
            throw new NullPointerException(CAR_NULL);

        for(int i=0; i<cars.length; i++){
            if(cars[i] != null && cars[i].getId() == car.getId()){
                return i;
            }
        }

        return -1;
    }

    public int findFirstEmptySlot(){
        for(int i=0; i<cars.length; i++){
            if(cars[i] == null){
                return i;
            }
        }
        return -1;
    }

    public void removeCar(RaceCar car){
        if(car == null)
            throw new NullPointerException(CAR_NULL);

        int indexFindCar = findCar(car);
        if(indexFindCar == -1)
            throw new IllegalArgumentException(CAR_NOT_FOUND);
        cars[indexFindCar] = null;
        numCars--;
    }
}
