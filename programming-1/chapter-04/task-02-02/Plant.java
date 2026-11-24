class Plant {

    double height;
    String type;
    int waterLevel;

    void grow(int sunlightHours) {
        this.height += sunlightHours * 0.5;
    }

    void water(int amount) {
        this.waterLevel += amount;
    }

    boolean needsWater() {
        if (waterLevel < 5) {
            return true;
        } else {
            return false;
        }
    }
}
