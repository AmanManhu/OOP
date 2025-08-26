public class Warrior extends Hero{
    public Warrior(int hp, String superAbility, int damage) {
        super(hp, superAbility, damage);

    }
    public void applySuperAbility(){
        System.out.println("Warrior применил суперспособность: + " + superAbility);
    }
}
