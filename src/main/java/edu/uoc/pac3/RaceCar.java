package edu.uoc.pac3;

public class RaceCar {
    public static final String INVALID_AERODYNAMICS = "[ERROR] Aerodynamics must be at least 100.0";
    public static final String INVALID_BUILD_YEAR = "[ERROR] Build year must be between 1950 and 2026";
    public static final String INVALID_MAIN_SPONSOR = "[ERROR] Main sponsor cannot be null, formed by only whitespace and must have at least 2 characters";
    public static final String INVALID_MODEL = "[ERROR] Model must have at least 3 characters";
    private static final int MAX_BUILD_YEAR = 2026;
    private static final double MIN_AERODYNAMICS = 100.0;
    private static final int MIN_BUILD_YEAR = 1950;
    private static final int MIN_MAIN_SPONSOR_LENGTH = 2;
    private static final int MIN_MODEL_LENGTH = 3;
    public static final String NO_ENGINE_INSTALLED = "[ERROR] Cannot race without an installed engine";
    private double aerodynamics;
    private int buildYear;
    private Engine engine;
    private String mainSponsor;
    private String model;
    /************************************************/
    private int id;
    private static int nextId = 1;
    /************************************************/
    // Ejercicio 3
    public static final String INVALID_TYRE_COMPOUND = "[ERROR] Tire compound cannot be null";
    private TyreCompound tyreCompound;

    public RaceCar(String model, int buildYear, double aerodynamics, String mainSponsor, TyreCompound tyreCompound){
        setModel(model);
        setBuildYear(buildYear);
        setAerodynamics(aerodynamics);
        setMainSponsor(mainSponsor);

        //Ejercicio 3
        setTyreCompound(tyreCompound);

        //Ejercicio 2
        this.id = nextId;
        incNextId();
    }

    public RaceCar(
            String model, int buildYear, double aerodynamics, String mainSponsor, TyreCompound tyreCompound,
            String manufacturer, int cylinders, int horsepower, double usageHours,
            boolean isHybrid
                   ){
        setModel(model);
        setBuildYear(buildYear);
        setAerodynamics(aerodynamics);
        setMainSponsor(mainSponsor);

        //Ejercicio 3
        setTyreCompound(tyreCompound);

        try{
            setEngine(manufacturer, cylinders, horsepower, usageHours, isHybrid);
        } catch (IllegalArgumentException e) {
            this.engine = null;
        }

        //Ejercicio 2
        //setId(id);
        this.id = nextId;
        incNextId();
    }


    public double getAerodynamics() {
        return aerodynamics;
    }

    private void setAerodynamics(double aerodynamics) {
        if(aerodynamics<MIN_AERODYNAMICS)
            throw new IllegalArgumentException(INVALID_AERODYNAMICS);
        else
            this.aerodynamics = aerodynamics;
    }

    public int getBuildYear() {
        return buildYear;
    }

    private void setBuildYear(int buildYear) {
        if(buildYear<MIN_BUILD_YEAR || buildYear>MAX_BUILD_YEAR)
            throw new IllegalArgumentException(INVALID_BUILD_YEAR);
        else
            this.buildYear = buildYear;
    }

    public Engine getEngine() {
        return engine;
    }

    public String getMainSponsor() {
        return mainSponsor;
    }

    private void setMainSponsor(String mainSponsor) {
        if(mainSponsor == null || mainSponsor.trim().length()<MIN_MAIN_SPONSOR_LENGTH)
            throw new IllegalArgumentException(INVALID_MAIN_SPONSOR);
        String clean = mainSponsor.trim().toLowerCase();
        this.mainSponsor = clean.substring(0,1).toUpperCase()+clean.substring(1);
    }

    public String getModel() {
        return model;
    }

    private void setModel(String model) {
        if(model == null || model.trim().length()<MIN_MODEL_LENGTH)
            throw new IllegalArgumentException(INVALID_MODEL);

        this.model = model.trim();
    }

    /***********************************************/
    public double race(){
        if(engine == null)
            throw new IllegalStateException(NO_ENGINE_INSTALLED);

        return engine.getHorsepower()*aerodynamics/100;
    }

    private void setEngine(String manufacturer, int cylinders, int horsepower, double usageHours, boolean isHybrid) {
        this.engine = new Engine(manufacturer, cylinders, horsepower, usageHours, isHybrid);
    }

    /***********************************************/
    private static void incNextId(){
        nextId++;
    }

    public int getId() {
        return id;
    }
    /***********************************************/
    // Ejercicio 3
    /***********************************************/
    public TyreCompound getTyreCompound() {
        return tyreCompound;
    }

    public void setTyreCompound(TyreCompound tyreCompound) {
        if(tyreCompound == null)
            throw new IllegalArgumentException(INVALID_TYRE_COMPOUND);

        this.tyreCompound = tyreCompound;
    }
}
