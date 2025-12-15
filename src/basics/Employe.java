public class Employee {
    private int id;
    private String name;
    private String department;

    // Default constructor
    public Employee() {
        this.id = 0;
        this.name = "Unknown";
        this.department = "Not Assigned";
    }

    // Constructor with ID and Name
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
        this.department = "Not Assigned";
    }

    // Constructor with all fields
    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Display method
    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Department: " + department);
    }
}package basics;

public class Employe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
