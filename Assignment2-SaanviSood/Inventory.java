// Student name: Saanvi Sood
// Student number: 20459726
// Submission date: 09/03/2026
// Course code: ELEC 279

import java.util.List;
import java.util.LinkedList;
import java.util.Iterator;

public class Inventory {
    private List inventory;

    // constructor
    public Inventory() {
        inventory = new LinkedList();
    }

    // adds new instrument to inventory based on type of spec provided
    public void addInstrument(
        String serialNumber, 
        double price, 
        InstrumentSpec iSpec) {

        Instrument instrument = null;

        // check if spec is a GuitarSpec and create Guitar object accordingly
        if (iSpec instanceof GuitarSpec) {
            instrument = new Guitar(serialNumber, price, (GuitarSpec) iSpec);
        }
        // check if spec is a GuitarSpec and create Guitar object accordingly
        else if (iSpec instanceof MandolinSpec) {
            instrument = new Mandolin(serialNumber, price, (MandolinSpec) iSpec);
        }

        // only add instrument if it was successfully created
        if (instrument != null) {
            inventory.add(instrument);
        }
    }

    // searches inventory for guitars matching given GuitarSpec
    public List search(GuitarSpec gspec) {
        List guitarList = new LinkedList();
        Iterator it = inventory.iterator();

        while (it.hasNext()) {
            // grab the next item once and save it to avoid skipping items
            Object obj = it.next();
            if (obj instanceof Guitar) {
                // downcast Guitar
                Guitar guitar = (Guitar) obj;
                // check if the guitar's spec matches search criteria
                if (gspec.matches(guitar.getSpec())) {
                    guitarList.add(guitar);
                }
            }
        }
        return guitarList;
    }

    // searches inventory for guitars matching given MandolinSpec
    public List search(MandolinSpec mspec) {
        List mandolinList = new LinkedList();
        Iterator it = inventory.iterator();

        while (it.hasNext()) {
            // grab the next item once and save it to avoid skipping items
            Object obj = it.next();
            if (obj instanceof Mandolin) {
                // downcast Mandolin
                Mandolin mandolin = (Mandolin) obj;
                // check if the mandolin's spec matches the search criteria
                if (mspec.matches(mandolin.getSpec())) {
                    mandolinList.add(mandolin);
                }
            }
        }
        return mandolinList;
    }

    // print method to match format specified
    public void printInventory() {
        System.out.println("Inventory :");
        Iterator it = inventory.iterator();
        while (it.hasNext()) {
            Object obj = it.next();
            // printing guitar details if Guitar object
            if (obj instanceof Guitar) {
                Guitar guitar = (Guitar) obj;
                GuitarSpec spec = (GuitarSpec) guitar.getSpec();
                System.out.println("Guitar : " + guitar.getSerialNumber() + " " +
                    guitar.getPrice() + " " +
                    spec.getModel() + " " +
                    spec.getBuilder() + " " +
                    spec.getType() + " " +
                    spec.getTopWood() + " " +
                    spec.getBackWood());
            // printing mandolin details if Mandolin object
            } else if (obj instanceof Mandolin) {
                Mandolin mandolin = (Mandolin) obj;
                MandolinSpec spec = (MandolinSpec) mandolin.getSpec();
                System.out.println("Mandolin : " + mandolin.getSerialNumber() + " " +
                    mandolin.getPrice() + " " +
                    spec.getModel() + " " +
                    spec.getBuilder() + " " +
                    spec.getType() + " " +
                    spec.getTopWood() + " " +
                    spec.getBackWood());
            }
        }
        System.out.println(": End");
    }
}