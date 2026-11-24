class Main {

    public static void main(String[] args) {
        Plant plant = new Plant();
        plant.waterLevel = 3;

        int waterAmount = 2;
        plant.water(waterAmount);

        System.out.println(waterAmount);        // prints 2
        System.out.println(plant.waterLevel);   // prints 5


        short smallAmount = 2;
        plant.water(2);             // compiles correctly
        // plant.water();           // compiler error
        // plant.water(2, 3);       // compiler error
        // plant.water(2.0);        // compiler error
        plant.water(smallAmount);   // compiles correctly
    }

} 
