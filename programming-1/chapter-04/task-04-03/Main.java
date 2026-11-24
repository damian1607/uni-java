class Main{

    public static void main(String[] args) {

        double height1 = 5.0;
        double height2 = 5.0;
        System.out.println(height1 == height2);     // prints true

        Plant plant1 = new Plant();
        Plant plant2 = new Plant();
        plant1.setHeight(1.0);
        plant2.setHeight(1.0);
        plant1.setType("Cactus");
        plant2.setType("Cactus");
        plant1.setWaterLevel(3);
        plant2.setWaterLevel(3);
        System.out.println(plant1 == plant2);       // prints false because these variables point to different objects on the heap

        plant1.setWaterLevel(2);
        plant2.setWaterLevel(6);
        System.out.println(plant1.needsWater());    // prints true
        System.out.println(plant2.needsWater());    // prints false
        
        Plant plant3 = plant1;
        System.out.println(plant1 == plant3);       // prints true because these variables point to the same object on the heap
        plant3.water(3);
        System.out.println(plant1.getWaterLevel()); // prints 5
        System.out.println(plant2.getWaterLevel()); // prints 6
        System.out.println(plant3.getWaterLevel()); // prints 5

        plant1.setType("Cactus");
        plant2.setType("Rose");
        System.out.println(plant1.getType().equals(plant2.getType()));  // prints false
        plant1.setType("Rose");
        System.out.println(plant1.getType().equals(plant2.getType()));  // prints true
    }

}
