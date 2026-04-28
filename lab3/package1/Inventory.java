package package1;

import java.util.Iterator;
import java.util.LinkedList;

public class Inventory {
	private LinkedList<Guitar> guitarList;
	public Inventory() {
		guitarList = new LinkedList<>();
	}
	
	
	public void addGuitar(String serialNo, double priceSet, Builder builder, String model, 
			Type type, Wood topWood, Wood backWood) 
	{
		Guitar guitarObj = new Guitar(serialNo, priceSet, builder, model, type, topWood, backWood);
		
		 guitarList.add(guitarObj);
	}
	
	public Guitar getGuitar(String serialNo) {
		for(Guitar g : guitarList) {
			if(g.getSerialNumber() == serialNo) {
				return g;
			}
		}
		return null;
	}
	
	public LinkedList<Guitar> search(GuitarSpec searchObj){
		LinkedList<Guitar> matchingGuitars = new LinkedList<Guitar>();
		Iterator<Guitar> it = guitarList.iterator();
		
		while(it.hasNext()){
			Guitar item = it.next();
			boolean matches = true;
			//Implement Your search
			if(searchObj.getType() != null && searchObj.getType() != item.getSpec().getType()){
				matches = false;
			}
			if(searchObj.getBuilder() != null && searchObj.getBuilder() != item.getSpec().getBuilder()) {
				matches = false;
			}
			if(searchObj.getTopWood() != null && searchObj.getTopWood() != item.getSpec().getTopWood()) {
				matches = false;
			}
			if(searchObj.getBackWood() != null && searchObj.getBackWood() != item.getSpec().getBackWood()) {
				matches = false;
			}
			
			if(matches == true) {
				matchingGuitars.add(item);
			}
		}
		return matchingGuitars;
	}

	public void printSearchResults(LinkedList<Guitar> search) {
		System.out.println("Matching guitars:");
	    for (Guitar g : search) {
	        System.out.println("Serial: " + g.getSerialNumber() +
	                           ", Builder: " + g.getSpec().getBuilder() +
	                           ", Model: " + g.getSpec().getModel() +
	                           ", Type: " + g.getSpec().getType() +
	                           ", Top Wood: " + g.getSpec().getTopWood() +
	                           ", Back Wood: " + g.getSpec().getBackWood() +
	                           ", Price: $" + g.getPrice());
	    }
	}
	
	//
	// public void printInventory(){
    //     System.out.println("Inventory : ");
    //     for (int i = 0; i < guitarArray.length; i++) {
    //         if (guitarArray[i] == null) {
    //             continue;
    //         }
    //         else {
    //             System.out.println(
    //                 "Serial number: " + guitarArray[i].getSerialNumber() +
    //                 ", Price: " + guitarArray[i].getPrice() +
    //                 ", Builder: " + guitarArray[i].builder +
    //                 ", Model: " + guitarArray[i].model +
    //                 ", Type: " + guitarArray[i].type +
    //                 ", Top wood: " + guitarArray[i].topWood +
    //                 ", Back wood: " + guitarArray[i].backWood
    //             );
    //         }
    //     }
    //     System.out.println(": End");
	// }
	//
	    public static void main(String[] args) {
	        Inventory invObj = new Inventory();

	        invObj.addGuitar("X7X 0Y8", 208.99, Builder.FENDER, "AXp",
	                Type.ELECTRIC, Wood.ALDER, Wood.ALDER);

	        invObj.addGuitar("X1X 0Y0", 679.99, Builder.FENDER, "AP88",
	                Type.ELECTRIC, Wood.MAHOGONY, Wood.CANADIAN_MAPLE);

	        invObj.addGuitar("X1X 0Y0", 788.99, Builder.FENDER, "AV123",
	                Type.ELECTRIC, Wood.MAHOGONY, Wood.BRAZILIAN_ROSEWOOD);

	        invObj.addGuitar("X2P 0Z2", 3088.5, Builder.MARTIN, "D-28",
	                Type.ACOUSTIC, Wood.BRAZILIAN_ROSEWOOD, Wood.SITKA);

	        invObj.addGuitar("K7C 0Y8", 1007.90, Builder.GIBSON, "Les Paul Standard",
	                Type.ELECTRIC, Wood.MAHOGONY, Wood.CANADIAN_MAPLE);
	        // Define Alex's preferred guitar
	        GuitarSpec whatAlexLikes = new GuitarSpec(Builder.FENDER, null, Type.ELECTRIC, Wood.MAHOGONY, null);
	        
	        invObj.printSearchResults(invObj.search(whatAlexLikes));
        }
}
