package task3;

public class Student {
    int ID;
    String name;
    String mail;

    public Student(int ID,String name,String mail){
        this.ID=ID;
        this.name=name;
        this.mail=mail;
    }

    @Override
    public boolean equals(Object obj) {

        if (obj instanceof Student) {
            Student other = (Student) obj;
            return this.ID == other.ID;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(ID);
    }
}
