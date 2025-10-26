public class User{
    public String name;
    public String email;

    //constructor
    public User(String name, String em){
        this.name = name;
        this.email = em;
        System.out.println("User Mentor Con");
    }

    public void displayInfo() {
        //
        System.out.println("Name: " + this.name + ", Email: " + this.email);
        System.out.println();
        //
    }

}