abstract class EnergySource {
    int SourceId;
    String SourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy) {
        SourceId = id;
        SourceName = name;
        energyGenerated = energy;
    }

    // Changed return type from void to double
    abstract double calculateEfficiency();

    public void display() {
        System.out.println("SourceID: " + SourceId);
        // Fixed variable from SourceId to SourceName
        System.out.println("Source Name: " + SourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        // Added efficiency output
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int id, String name, double energy) {
        super(id, name, energy);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class EnergyDemo {
    public static void main(String[] args) {
        EnergySource source;

        source = new SolarEnergy(101, "Solar panel", 4000);
        System.out.println("---Solar Energy Details---");
        source.display();

        System.out.println();

        source = new WindEnergy(102, "Wind Turbine", 6000);
        System.out.println("---Wind Energy Details---");
        source.display();
        
        
        System.out.println("Preethi M");
        System.out.println("1BM26CS568-T");
    }
}
