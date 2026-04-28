
public class Inventory {
	private Guitar guitarArray[];
	public Inventory() {
		guitarArray = new Guitar[10];
	}
	
	public void addGuitar(String serialNo, double priceSet, String builder, String model, 
			String type, String topWood, String backWood) 

			
	{
		Guitar guitarObj = new Guitar(serialNo, priceSet, builder, model, type, topWood, backWood);

		
		int findSpace = insertGuitar();
		if(findSpace >=0 && findSpace<guitarArray.length) {
			/*
			 * If insertGuitar() returns a valid index, then
			 * you will insert the guitarObj in the guitarArray
			 * */
			guitarArray[findSpace] = guitarObj;
		}
	}
	
	public int insertGuitar() {
		int findEmptySpace = -1;
		/*
		 * This method returns the index of the smallest index of array which is empty 
		 * You have to insert new guitar objects into the Array.
		 * But to insert into the Array, you have to first find out an empty
		 * space, also need to check that Array has not been full.
		*/
		for (int i = 0; i < guitarArray.length; i++) {
			if (guitarArray[i] == null) {
				findEmptySpace = i;
				return findEmptySpace;
			}
		}
		if (findEmptySpace == -1) {
			System.out.println("Inventory is full");
		}
		return findEmptySpace;
	}
	
	public void printInventory(){
		System.out.println("Inventory : ");
		/*
		 * Print the whole inventory
		 * */
		for (int i = 0; i < guitarArray.length; i++) {
			if (guitarArray[i] == null) {
				continue;
			}
			else {
				System.out.println(
					"Serial number: " + guitarArray[i].getSerialNumber() +
					", Price: " + guitarArray[i].getPrice() +
					", Builder: " + guitarArray[i].getBuilder() +
					", Model: " + guitarArray[i].getModel() +
					", Type: " + guitarArray[i].getType() +
					", Top wood: " + guitarArray[i].getTopWood() +
					", Back wood: " + guitarArray[i].getBackWood()
				);
			}
		}
		System.out.println(": End");
	}
	
	public Guitar searchForGuitar(Guitar key) {
		Guitar foundItem = null;
		/*
		 * Search method to find guitar through all the guitar properties.
		 * */
		for (int i = 0; i < guitarArray.length; i++) {
			if (guitarArray[i] != null) {
				if (guitarArray[i].getBuilder().equalsIgnoreCase(key.getBuilder()) &&
				guitarArray[i].getModel().equalsIgnoreCase(key.getModel()) &&
				guitarArray[i].getType().equalsIgnoreCase(key.getType()) &&
				guitarArray[i].getTopWood().equalsIgnoreCase(key.getTopWood()) &&
				guitarArray[i].getBackWood().equalsIgnoreCase(key.getBackWood())) {

					foundItem = guitarArray[i];
					return foundItem;
				}
			}
		}
		return foundItem;
	}
	
	public void findGuitar(Guitar clientWants) {
		//Here we are searching for a guitar.
		Guitar item = searchForGuitar(clientWants);
		
		//We print what our search method returns
		if( item == null) {
			System.out.println("Sorry We dont have anything for you");
		}else {
			System.out.print("Here's what we got: ");
			System.out.println(item.getSerialNumber() + " " + item.getPrice() + " "+ item.getModel() + " "+
					item.getBuilder()+" "+ item.getType()+ " " + item.getTopWood()+ " " + item.getBackWood());
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Inventory invRef = new Inventory();
		System.out.println("Inventory Size: " + invRef.guitarArray.length); //Print Array Size
		
		invRef.addGuitar("X7X 0Y8", 208.99, "FENDER", "AXp", "ELECTRIC", "ALDER", "ALDER");
		invRef.printInventory();
		invRef.addGuitar("PCQ 288", 208.99, "FENDER", "AP88", "ELECTRIC", "MAHOGONY", "CANADIAN_MAPLE");
		invRef.addGuitar("X78 9V5", 208.99, "GIBSON", "Les Paul Standard", "ELECTRIC", "MAHOGONY", "CANADIAN_MAPLE");
		invRef.printInventory();
		invRef.addGuitar("X2P 0Z2", 3088.5, "MARTIN", "D-28", "ACOUSTIC", "BRAZILIAN_ROSEWOOD", "SITKA");
		
		//Create a search by Client Specification
		Guitar whatClientLikes = new Guitar("GIBSON", "Les Paul Standard", "ELECTRIC", "MAHOGONY", "CANADIAN_MAPLE");
		invRef.findGuitar(whatClientLikes);
	}

}