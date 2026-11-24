class Main {

    public static void main(String[] args) {
        Plant plant = new Plant();

        plant.grow(4);
        System.out.println(plant.height);   // prints 2.0
        plant.grow(5);
        System.out.println(plant.height);   // prints 4.5
        plant.grow(10);
        System.out.println(plant.height);   // prints 9.5
    }

}
