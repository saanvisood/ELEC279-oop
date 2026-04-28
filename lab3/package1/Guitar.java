package package1;

public class Guitar {
	private String serialNumber; 
	private double price;
	private GuitarSpec spec;
	
	public Guitar(String serialNo, double priceSet, Builder builder, String model, Type type, Wood topWood, Wood backWood) {
		this.spec = new GuitarSpec(builder, model, type, topWood, backWood);
		setSerialNumber(serialNo);
		setPrice(priceSet);
	}
	
	private void setSerialNumber(String serialNo) {
		this.serialNumber = serialNo;
	}
	private void setPrice(double priceSet){
		if(priceSet > 0) {
			this.price = priceSet;
		}
	}
	
	public String getSerialNumber() {
		return this.serialNumber;
	}
	
	public double getPrice() {
		return this.price;
	}	
	public GuitarSpec getSpec() {
		return this.spec;
	}
}
