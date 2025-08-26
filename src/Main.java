//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Hero[] hero = {
                new Warrior(200, "Критический", 20),
                new Magic(230, "лечение", 12),
                new Magic(300, "Огненный шар", 40)
        };
        for (Hero hero1 : hero){
            hero1.applySuperAbility();
        if (hero1 instanceof Medic) {
            Medic medic = (Medic) hero1;
            medic.increaseExperience();
        }}
        }
        }
