public abstract class Hero implements HavingSuperAbility {
    protected int damage;
    protected int hp;
    protected String superAbility;

    public Hero(int hp, String superAbility, int damage) {
this.hp=hp;
this.superAbility=superAbility;
this.damage=damage;



    }
    public abstract void applySuperAbility();
}