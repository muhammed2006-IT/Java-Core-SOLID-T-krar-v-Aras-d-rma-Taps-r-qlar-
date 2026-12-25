package task7;

public interface Swimable {
     default void move(){
         System.out.println("It's swiming.....");
     }
}
