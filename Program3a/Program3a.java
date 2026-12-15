abstract class EnergySource {
    int sourceId;
    String sourceName;
    double energyGenerated; // in kWh

    EnergySource(int sourceId, String sourceName, double energyGenerated) {
        this.sourceId = sourceId;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }

    abstract double calculateEfficiency();

    void display() {
        System.out.println("Source ID: " + sourceId + " | Source Name: " + sourceName +
                " | Energy Generated: " + energyGenerated + " kWh");
        System.out.printf("Efficiency: %.2f%%%n", calculateEfficiency());
    }
}

class SolarEnergy extends EnergySource {
    SolarEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource {
    WindEnergy(int sourceId, String sourceName, double energyGenerated) {
        super(sourceId, sourceName, energyGenerated);
    }

    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}

public class Program3a {
    public static void main(String[] args) {
        System.out.println("Name: Yyug Mohapatro");
        System.out.println("=== Program 3a: Energy Source (Abstract Class) ===\n");

        EnergySource ref; // superclass reference

        // Dynamic method dispatch: ref points to a SolarEnergy object
        ref = new SolarEnergy(1, "Pavagada Solar Park", 4200);
        System.out.println("--- Solar Energy ---");
        ref.display();

        // Dynamic method dispatch: ref now points to a WindEnergy object
        ref = new WindEnergy(2, "Chitradurga Wind Farm", 6500);
        System.out.println("\n--- Wind Energy ---");
        ref.display();
        System.out.println("\nName: Yyug Mohapatro | USN: 1BM25CS321");
    }
}
