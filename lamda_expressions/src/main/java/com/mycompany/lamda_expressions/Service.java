// ===== Appliance Classes (AssUMED to exist) =====
class Television {
    void switchOn() {
        System.out.println("Television switched ON");
    }

    void adjustVolume() {
        System.out.println("Television volume adjusted");
    }

    void switchOff() {
        System.out.println("Television switched OFF");
    }
}

class AirConditioner {
    void powerOn() {
        System.out.println("Air Conditioner powered ON");
    }

    void setTemperature() {
        System.out.println("Air Conditioner temperature set");
    }

    void powerOff() {
        System.out.println("Air Conditioner powered OFF");
    }
}

class WashingMachine {
    void start() {
        System.out.println("Washing Machine started");
    }

    void wash() {
        System.out.println("Washing Machine washing clothes");
    }

    void stop() {
        System.out.println("Washing Machine stopped");
    }
}

// ===== Functional Interfaces =====
@FunctionalInterface
interface TelevisionService {
    void service(Television tv);
}

@FunctionalInterface
interface AirConditionerService {
    void service(AirConditioner ac);
}

@FunctionalInterface
interface WashingMachineService {
    void service(WashingMachine wm);
}

// ===== House Class =====
class House {

    void serviceTelevision(Television tv, TelevisionService service) {
        System.out.println("\n--- Television Service ---");
        service.service(tv);
    }

    void serviceAirConditioner(AirConditioner ac, AirConditionerService service) {
        System.out.println("\n--- Air Conditioner Service ---");
        service.service(ac);
    }

    void serviceWashingMachine(WashingMachine wm, WashingMachineService service) {
        System.out.println("\n--- Washing Machine Service ---");
        service.service(wm);
    }
}

// ===== Main Class =====
public class Service {
    public static void main(String[] args) {

        House house = new House();

        Television tv = new Television();
        AirConditioner ac = new AirConditioner();
        WashingMachine wm = new WashingMachine();

        house.serviceTelevision(tv, t -> {
            t.switchOn();
            t.adjustVolume();
            t.switchOff();
        });

        house.serviceAirConditioner(ac, a -> {
            a.powerOn();
            a.setTemperature();
            a.powerOff();
        });

        house.serviceWashingMachine(wm, w -> {
            w.start();
            w.wash();
            w.stop();
        });
    }
}
