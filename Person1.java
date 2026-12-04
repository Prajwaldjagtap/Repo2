public class Person1 {
	public static void main(String []args){
     private String name;
     private Date birthDate; 
	
	public Person1(String name, int day, int month, int year) {
        this.name = name;
        this.birthDate = new Date(day, month, year); 
    }

    public Person1(String name, Date birthDate) {
        this.name = name;
        this.birthDate = birthDate; 
    }

    @Override
    public String toString() {
        return ("Name: " + name + ", Date of Birth: " + birthDate);
    }
	}
}