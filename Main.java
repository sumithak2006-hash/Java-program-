interface GasolineEngine {
    void refuel();
}

interface ElectricMotor {
    void recharge();
}

class HybridCar implements GasolineEngine, ElectricMotor {

    public void refuel() {
        System.out.println("Car is refueled");
    }

    public void recharge() {
        System.out.println("Car is recharged");
    }
}

public class Main {
    public static void main(String[] args) {
        HybridCar car = new HybridCar();
        car.refuel();
        car.recharge();
    }
}