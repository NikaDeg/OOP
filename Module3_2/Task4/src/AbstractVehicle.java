abstract class AbstractVehicle implements Vehicle{
    protected int wheels;
    protected double distance;
    protected double fuelSpent;


    AbstractVehicle(int wheels,double distance, double fuelSpent){
        this.wheels = wheels;
        this.distance = distance;
        this.fuelSpent = fuelSpent;
    }

    public int getWheels(){
        return wheels;
    }
    void setNumberOfWheels(int wheels){
        this.wheels = wheels;
    };

    abstract void makeSound();
}
