package app;

public class MagicStrategy implements AttackStrategy {
    public String getName() {
        return "Магия";
    }

    public int calculate(int basePower) {
        return basePower * 2;
    }
}
