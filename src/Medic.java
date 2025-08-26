public class Medic extends Hero{
     private int healpoints;
    public Medic(int hp, String superAbility, int damage,int healpoints) {
        super(hp, superAbility, damage);
        this.healpoints = healpoints;
    }
    public void applySuperAbility(){
        System.out.println("Medic принимает суперспособность: " + superAbility);
    }
    public void increaseExperience(){
        int increase = (int)(healpoints * 0.1);
        healpoints += increase;
        System.out.println("Опыт увеличен у Медика: " + healpoints + increase);
    }
}
