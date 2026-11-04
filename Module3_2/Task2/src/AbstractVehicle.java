abstract class AbstractVehicle implements Vehicle{
    int wheels;

    AbstractVehicle(int wheels){
        this.wheels = wheels;
    }

    public int getWheels(){
        return wheels;
    }
    void setNumberOfWheels(int wheels){
        this.wheels = wheels;
    };

    abstract void makeSound();
}
