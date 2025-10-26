import java.util.ArrayList;

public class Main {


    public static void main(String[] args) {

//        User ranil = new User("Ranil","sirikottuwa@gmail.com");
//
//        System.out.println(ranil.name);
//
//
//        User Sajith = new User("Sajith","autocratic@gmail.com");
//
//        ranil.displayInfo();
//        Sajith.displayInfo();

        ArrayList<String> subjects = new ArrayList<>();
        subjects.add("Sinhala");

//        Mentor tharana = new Mentor("Tharana","t@g",subjects, 4 );
////        tharana.displayInfo();
////        System.out.println(tharana.name);
//
//        User u1 = new User("kkk","ff");
//
//        Student ryan = new Student("Ryan", "g@a", 334);
////        ryan.displayInfo();

        MainMentor mm = new MainMentor("Sachith","t@g",subjects, 4,40);


    }
}