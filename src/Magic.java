public class Magic extends Hero {
    public Magic(int hp, String superAbility, int damage) {
        super(hp, superAbility, damage);
    }
    public void applySuperAbility(){
        System.out.println("Magic применил способность: " + superAbility);
    }
}
