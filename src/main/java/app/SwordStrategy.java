package app;

public class SwordStrategy implements AttackStrategy {
    public String getName() {
        return "Меч";
    }

    public int calculate(int basePower) {
        return basePower;
    }
}
