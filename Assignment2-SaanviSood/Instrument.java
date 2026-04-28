// Student name: Saanvi Sood
// Student number: 20459726
// Submission date: 09/03/2026
// Course code: ELEC 279

public abstract class Instrument {

    private String serialNumber;
    private double price;
    private InstrumentSpec iSpec;

    // constructor
    public Instrument(
        String serialNumber, 
        double price, 
        InstrumentSpec iSpec) {
        
        this.serialNumber = serialNumber;
        this.price = price;
        this.iSpec = iSpec;
    }

    // getters and setters
    public String getSerialNumber() {
        return this.serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setSpec(InstrumentSpec iSpec) {
        this.iSpec = iSpec;
    }

    public InstrumentSpec getSpec() {
        return this.iSpec;
    }
}