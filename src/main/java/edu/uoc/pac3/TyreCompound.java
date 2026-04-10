package edu.uoc.pac3;

public enum TyreCompound {
    HARD("Hard", 80, 10),
    MEDIUM("Medium", 100, 15),
    SOFT("Soft", 120, 25),
    QUALIFYING("Qualifying", 150, 40);

    private final String description;
    private final int grip;
    private final int speedBonus;

    TyreCompound(String description, int grip, int speedBonus){
        this.description = description;
        this.grip = grip;
        this.speedBonus = speedBonus;
    }

    public String getDescription() {
        return description;
    }

    public int getGrip() {
        return grip;
    }

    public int getSpeedBonus() {
        return speedBonus;
    }

    public TyreCompound getNextCompound(){
        switch (this){
            case HARD -> {
                return MEDIUM;
            }case MEDIUM -> {
                return SOFT;
            }case SOFT -> {
                return QUALIFYING;
            }case QUALIFYING -> {
                return QUALIFYING;
            }
            default -> throw new IllegalStateException("Unexpected value: " + this);
        }
    }

    public double getTotalPerformance(){
        return 1.5*getGrip() + 2.5*getSpeedBonus();
    }

    /**********************************/

    public static TyreCompound getType(String description) {
        for(TyreCompound value : TyreCompound.values()){
            if(value.getDescription().equals(description)){
                return value;
            }
        }

        return null;
    }
}
