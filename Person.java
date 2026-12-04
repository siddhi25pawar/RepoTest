package utility;

public class Person {
    private String name;
    private Date dob; 

    public Person(String nm, int d, int m, int y) {
        this.name = nm;
        this.dob = new Date(d, m, y);   
  }

    public void display() {
        System.out.println("Name: " + name + " DOB:  " + dob.display());
    }
}
