package app;

public class BowStrategy implements AttackStrategy {
    public String getName() {
        return "Лук";
    }

    public int calculate(int basePower) {
        return basePower + 10;
    }
}
