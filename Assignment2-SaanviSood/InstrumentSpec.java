// Student name: Saanvi Sood
// Student number: 20459726
// Submission date: 09/03/2026
// Course code: ELEC 279

public abstract class InstrumentSpec {
    public Builder builder;
    public String model;
    public Type type;
    public Wood backWood;
    public Wood topWood;

    // constructor
    public InstrumentSpec(
        Builder builder, 
        String model, 
        Type type, 
        Wood backWood, 
        Wood topWood) {

        this.builder = builder;
        this.model = model;
        this.type = type;
        this.backWood = backWood;
        this.topWood = topWood;
    }

    // getters
    public Builder getBuilder() {
        return this.builder;
    }

    public String getModel() {
        return this.model;
    }

    public Type getType() {
        return this.type;
    }

    public Wood getBackWood() {
        return this.backWood;
    }

    public Wood getTopWood() {
        return this.topWood;
    }

    public boolean matches(InstrumentSpec otherSpec) {
        // if builder doesn't match return false
        if (this.builder != otherSpec.builder) {
            return false;
        }

        // ensuring model string is not null, not empty, and matches other model
        if (this.model != null && 
        !this.model.isEmpty() && 
        !this.model.equals(otherSpec.model)) {

            return false;
        }

        // checking type
        if (this.type != otherSpec.type) {
            return false;
        }

        // checking backWood
        if (this.backWood != otherSpec.backWood) {
            return false;
        }

        // checking topWood
        if (this.topWood != otherSpec.topWood) {
            return false;
        }

        // return true if all checks pass
        return true;
    }
}