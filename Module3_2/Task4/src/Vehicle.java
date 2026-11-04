interface Vehicle {
    default void start(){
        System.out.println("Vehicle is starting...");
    }
    default void stop(){
        System.out.println("Vehicle is stopping...");
    }
    default String getInfo(){
        String info = "";
        return info;
    }
    double calculateFuelEfficiency();
}
