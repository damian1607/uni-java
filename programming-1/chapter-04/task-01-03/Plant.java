class Plant {

    double height;
    String type;
    int waterLevel;

    public static void main(String[] args) {
        Plant plant = new Plant();

        System.out.println(plant.height);       // prints 0.0
        System.out.println(plant.type);         // prints null
        System.out.println(plant.waterLevel);   // prints 0

        // double localHeight;
        // System.out.println(localHeight);     // compiler error: variable might not have been initialized
        double localHeight = 2.55;
        System.out.println(localHeight);        // no error

        plant.height = 10.0;
        plant.type = "Stargazer Lily";
        plant.waterLevel = 2;

        System.out.println(plant.height);       // prints 10.0
        System.out.println(plant.type);         // prints Stargazer Lily
        System.out.println(plant.waterLevel);   // prints 2
    }

    void grow(int sunlightHours) {
        this.height += sunlightHours * 0.5;
    }
}
