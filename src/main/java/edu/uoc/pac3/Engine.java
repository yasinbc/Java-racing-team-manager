package edu.uoc.pac3;

public class Engine {
    public static final String INVALID_CYLINDERS = "[ERROR] Engine must have at least one cylinder";
    public static final String INVALID_HORSEPOWER = "[ERROR] Horsepower must be at least 500";
    public static final String INVALID_MANUFACTURER = "[ERROR] Manufacturer cannot be null, empty or formed by only whitespace";
    private static final int MIN_HORSEPOWER = 500;
    private int cylinders;
    private int horsepower = 500;
    private boolean isHybrid;
    private String manufacturer;
    private double usageHours;

    public Engine(String manufacturer, int cylinders, int horsepower, double usageHours, boolean isHybrid){
        setManufacturer(manufacturer);
        setCylinders(cylinders);
        setHorsepower(horsepower);
        setUsageHours(usageHours);
        setHybrid(isHybrid);
    }

    public int getCylinders() {
        return cylinders;
    }

    private void setCylinders(int cylinders) {
        if(cylinders<=0)
            throw new IllegalArgumentException(INVALID_CYLINDERS);
        else
            this.cylinders = cylinders;
    }

    public int getHorsepower() {
        return horsepower;
    }

    private void setHorsepower(int horsepower) {
        if(horsepower<MIN_HORSEPOWER)
            throw new IllegalArgumentException(INVALID_HORSEPOWER);
        else
            this.horsepower = horsepower;
    }

    public boolean isHybrid() {
        return isHybrid;
    }

    private void setHybrid(boolean hybrid) {
        //Asigna si el motor cuenta con sistema de recuperación de energía
        isHybrid = hybrid;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    private void setManufacturer(String manufacturer) {
        if(manufacturer == null || manufacturer.trim().isEmpty())
            //throw new IllegalArgumentException("[ERROR] Manufacturer cannot be null, empty or formed by only whitespace");
            throw new IllegalArgumentException(INVALID_MANUFACTURER);
        this.manufacturer = manufacturer.trim();
    }

    public double getUsageHours() {
        return usageHours;
    }

    private void setUsageHours(double usageHours) {
        //if(usageHours<0)
        //    this.usageHours = usageHours;
        this.usageHours = Math.max(0, usageHours);
    }
}
