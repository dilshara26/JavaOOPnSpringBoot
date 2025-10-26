import java.util.ArrayList;

public class Mentor extends User{
    public ArrayList<String> tuoring_subjects;
    public int experience;

    public Mentor(String name, String email, ArrayList<String> subjects, int experience){
        super(name,email);
        this.tuoring_subjects = subjects;
        this.experience = experience;
        System.out.println("Mentor Con");
    }

    public void create_availability(){
        System.out.println("Setting availability");
    }


}
