class Main {

    public static void main(String[] args) {
       Plant plant = new Plant();

       plant.setHeight(12.5);
       System.out.println(plant.getHeight());
       plant.setType("Stargazer Lily");
       System.out.println(plant.getType());
       plant.setWaterLevel(4);
       System.out.println(plant.getWaterLevel());

       // Testing validation of setters
       plant.setHeight(20.0);       // correct
       plant.setHeight(-5.0);       // prints error message
       plant.setWaterLevel(0);      // correct
       plant.setWaterLevel(10);     // correct
       plant.setWaterLevel(-1);     // prints error message
       plant.setWaterLevel(11);     // prints error message

       plant.grow(10);              // valid
       plant.grow(-5);              // invalid: must not be negative
       plant.setWaterLevel(5);
       plant.water(2);              // valid
       plant.water(-2);             // invalid: must not be negatrive
       plant.water(5);              // invalid: results in a value greater than 10
    }

}
