package task7;

public interface Flyable {
   // default void move()


    default void move(){
        System.out.println("It's flying.....");
    }
}
