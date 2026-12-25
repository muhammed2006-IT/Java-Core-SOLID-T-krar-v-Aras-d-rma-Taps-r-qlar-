package task7;

public class Duck implements Flyable ,Swimable{


    @Override
    public void move() {
        Flyable.super.move();
    }
}

//       Error
//Class 'Duck' must either be
// declared abstract or implement
// abstract method 'move()' in 'Flyable'