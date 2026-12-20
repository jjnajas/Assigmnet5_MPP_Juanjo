package Prob2;

public class DecoyDuck extends Duck {
    public DecoyDuck() {
        super(new CannotFly(), new MuteQuack());
    }

    @Override
    public void display() {
        System.out.println("  Displaying a Decoy duck.");
    }
}