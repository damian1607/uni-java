class Plant {

    private double height;
    private String type;
    private int waterLevel;

    public double getHeight() {
        return this.height;
    }

    public String getType() {
        return this.type;
    }

    public int getWaterLevel() {
        return this.waterLevel;
    }

    public void setHeight(double height) {
        if (height >= 0) {
            this.height = height;
        } else {
            System.out.println("The value for height must not be negative.");
        }
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setWaterLevel(int waterLevel) {
        if (waterLevel >= 0 && waterLevel <= 10) {
            this.waterLevel = waterLevel;
        } else {
            System.out.println("The value for waterLevel must be between 0 and 10");
        }
    }

    public void grow(int sunlightHours) {
        if (height > 0) {
            this.height += sunlightHours * 0.5;
        }
    }

    public void water(int amount) {
        if (amount > 0){
            int newWaterLevel = this.waterLevel + amount;
            if (newWaterLevel <= 10) {
                this.waterLevel = newWaterLevel;
            }
        }
    }

    public boolean needsWater() {
        if (waterLevel < 5) {
            return true;
        } else {
            return false;
        }
    }
}
