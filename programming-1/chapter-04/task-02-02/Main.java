class Main {

    public static void main(String[] args) {
        Plant plant = new Plant();

        plant.water(4);
        System.out.println(plant.needsWater());     // 4 < 5 -> true
        plant.water(1);
        System.out.println(plant.needsWater());     // 5 = 5 -> false
        plant.water(1);
        System.out.println(plant.needsWater());     // 6 > 5 -> false

        plant.waterLevel = 2;
        if (plant.needsWater()) {
            plant.water(3);
        }
        System.out.println(plant.waterLevel);
    }

}
