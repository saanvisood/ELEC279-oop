// Student name: Saanvi Sood
// Student number: 20459726
// Submission date: 09/03/2026
// Course code: ELEC 279

public class MandolinSpec extends InstrumentSpec {

    private Style style;

    // constructor
    public MandolinSpec(
        Builder builder, 
        String model, 
        Style style, 
        Type type, 
        Wood backWood, 
        Wood topWood) {

        super(builder, model, type, backWood, topWood);
        this.style = style;
    }
    
    // getter
    public Style getStyle() {
        return this.style;
    }

    // overriding matches()
    public boolean matches(InstrumentSpec otherSpec) {
        if (!super.matches(otherSpec)) {
            return false;
        }
        if (!(otherSpec instanceof MandolinSpec)) {
            return false;
        }
        MandolinSpec other = (MandolinSpec) otherSpec;
        if (this.style != other.getStyle()) {
            return false;
        }
        return true;
    }

}