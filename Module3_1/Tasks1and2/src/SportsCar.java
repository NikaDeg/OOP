public class SportsCar extends Car{
    public SportsCar(String typeName, double speed){
        super(typeName, speed);
    }

    @Override
    public double speedStep() {
        return 5.0;
    }

    @Override
    public double getGasolineConsumption() {
        return 5.0;
    }
}
