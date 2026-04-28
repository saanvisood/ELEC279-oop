// Student name: Saanvi Sood
// Student number: 20459726
// Submission date: 09/03/2026
// Course code: ELEC 279

import java.util.List;
import java.util.LinkedList;
import java.util.Iterator;

public class Main {
	
	public void printMatchingMandolin(List instrumentList){
		System.out.println("Matching Mandolins: ");
		// iterate through list of matching mandolins
		Iterator it = instrumentList.iterator();
		while (it.hasNext()) {
			// downcast to Mandolin and MandolinSpec to access specific methods
			Mandolin mandolin = (Mandolin) it.next();
			MandolinSpec spec = (MandolinSpec) mandolin.getSpec();
			// print mandolin details
			System.out.println(mandolin.getSerialNumber() + " " +
				mandolin.getPrice() + " " +
				spec.getModel() + " " +
				spec.getBuilder() + " " +
				spec.getType() + " " +
				spec.getTopWood() + " " +
				spec.getBackWood());
		}
		System.out.println("End");
	}
	
	public void printMatchingGuitar(List instrumentList){
		System.out.println("Matching Guitars: ");
		// iterate through list of matching guitars
		Iterator it = instrumentList.iterator();
		while (it.hasNext()) {
			// downcast to Guitar and GuitarSpec to access specific methods
			Guitar guitar = (Guitar) it.next();
			GuitarSpec spec = (GuitarSpec) guitar.getSpec();
			// print guitar details
			System.out.println(guitar.getSerialNumber() + " " +
				guitar.getPrice() + " " +
				spec.getModel() + " " +
				spec.getBuilder() + " " +
				spec.getType() + " " +
				spec.getTopWood() + " " +
				spec.getBackWood());
		}
		System.out.println("End");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Inventory invObj = new Inventory();
		
		GuitarSpec guitarSpec = new GuitarSpec(Builder.FENDER, "AXp", 6, Type.ELECTRIC, Wood.ALDER, Wood.ALDER);
		invObj.addInstrument("X7X 0Y8", 208.99, guitarSpec);
		
		guitarSpec = new GuitarSpec(Builder.FENDER, "AP88", 12, Type.ELECTRIC, Wood.MAHOGONY, Wood.CANADIAN_MAPLE);
		invObj.addInstrument("X1X 0Y0", 679.99, guitarSpec);
		
		
		MandolinSpec mandSpec = new MandolinSpec(Builder.MARTIN, "D-28", Style.TYPE_A, Type.ACOUSTIC, Wood.BRAZILIAN_ROSEWOOD, Wood.SITKA);
		invObj.addInstrument("X2P 0Z2", 388.5, mandSpec);
		
		mandSpec = new MandolinSpec(Builder.GIBSON, "Les Paul Standard", Style.TYPE_B, Type.ELECTRIC, Wood.MAHOGONY, Wood.CANADIAN_MAPLE);
		invObj.addInstrument("K7C 0Y8", 607.90, mandSpec);
		
		invObj.printInventory();
		
		
		Main main = new Main();
		MandolinSpec searchedMandolin = new MandolinSpec(Builder.GIBSON, "Les Paul Standard", Style.TYPE_B, Type.ELECTRIC, Wood.MAHOGONY, Wood.CANADIAN_MAPLE);
		main.printMatchingMandolin(invObj.search(searchedMandolin));
		
		GuitarSpec searchedGuitar= new GuitarSpec(Builder.FENDER, "AXp", 6, Type.ELECTRIC, Wood.ALDER, Wood.ALDER);
		main.printMatchingGuitar(invObj.search(searchedGuitar));
	}
}