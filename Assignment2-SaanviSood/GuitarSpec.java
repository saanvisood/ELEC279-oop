// Student name: Saanvi Sood
// Student number: 20459726
// Submission date: 09/03/2026
// Course code: ELEC 279

public class GuitarSpec extends InstrumentSpec {
    private int numStrings;

    // constructor
    public GuitarSpec(
        Builder builder, 
        String model, 
        int numStrings, 
        Type type, 
        Wood backWood, 
        Wood topWood) {

        super(builder, model, type, backWood, topWood);
        this.numStrings = numStrings;
    }
    
    // getter
    public int getNumStrings() {
        return this.numStrings;
    }

    // overriding matches()
    public boolean matches(InstrumentSpec otherSpec) {
        if (!super.matches(otherSpec)) {
            return false;
        }
        if (!(otherSpec instanceof GuitarSpec)) {
            return false;
        }
        GuitarSpec other = (GuitarSpec) otherSpec;
        if (this.numStrings != other.getNumStrings()) {
            return false;
        }
        return true;
    }
}