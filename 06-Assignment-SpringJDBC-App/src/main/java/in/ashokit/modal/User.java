package in.ashokit.modal;

public class User 
{
	private String name;
    private int id;
    private String location;
    
    public User( int id,String name, String location) {
        this.name = name;
        this.id = id;
        this.location = location;
    }
    public String getName() {
    	return name; 
    }
    public int getId() {
    	return id; 
    }
    public String getLocation() { 
    	return location; 
    }
}
