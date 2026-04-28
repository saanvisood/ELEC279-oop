// Student name: Saanvi Sood
// Student number: 20459726
// Submission date: 13/02/2026
// Course code: ELEC 279

package PersonAndDate;

public class Entity {
	private String name;
	private Date born;
	
	// Constructor
	public Entity(String name) {
		this.name = name;
		// Stops privacy leak issue
		this.born = new Date();
	}
	
	public Entity(String name, Date born)
	{
		this.name = name;
		this.born = new Date(born);
	}
	
	public Entity(Entity entity)
	{
		// Checks if entity is null
		if (entity == null) {
			System.out.println("Fatal error");
            System.exit(0);
		} else {
			name = entity.getName();
			born = entity.getBirthday();
		}
	}
	
	// Getter method for name
	public String getName() {
		return name;
	}
	
	// Getter method for birthday
	public Date getBirthday() {
		return born;
	}
	
	// toString() method for entity content
	public String toString() {
		return name + " was born on " + born.toString();
	}
	
	public boolean equals(Entity entity) {
		if (entity.name.equals(name) && entity.equals(born)) {
			return true;
		} else {
			return false;
		}
	}
}