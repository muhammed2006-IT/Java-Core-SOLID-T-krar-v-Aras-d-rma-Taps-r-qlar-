package task3;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Student s1=new Student(2,"Mahammad","maqa@gamil.com");
        Student s2=new Student(2,"Farid","farid@gamil.com");

        Set<Student> students = new HashSet<>();

        System.out.println(s1.equals(s2));

        students.add(s1);
        students.add(s2);

        System.out.println(students.size());
    }

    //hashCode metodu ID esasinda kodu qaytarir,
    // hasCode metodu yazilmasa idi tutaq ki
    // Idiler eyni di metdo yazilmayibsa hasCode ferqli sekilde ola biler
    // buna gore size() 2 vere biler amma metodu yazariq ID esasen edirik
    // beraber oldugu ucun HashSete birde tekrar olaraq atmir ve size() 1 verir
}
