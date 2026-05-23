package Design10_Prototype_Design_Pattern;

interface Ememy{

    Ememy clone();
    void showDetails();

}


class RobotEnemy implements Ememy{
    private String weapon;
    private int health;



    public RobotEnemy(String weapon,int health){

        this.weapon =weapon;
        this.health=health;
    }




    @Override
    public Ememy clone() {
        return new RobotEnemy(this.weapon, this.health);
    }

    @Override
    public void showDetails() {
        System.out.println(
                "Weapon: " + weapon +
                        ", Health: " + health);
    }

    public String getWeapon() {
        return weapon;
    }

    public void setWeapon(String weapon) {
        this.weapon = weapon;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}


public class Test {
    public static void main(String[] args) {
        // Original Object
        RobotEnemy enemy1 =
                new RobotEnemy("Gun", 100);

        // Clone Object
        RobotEnemy enemy2 =
                (RobotEnemy) enemy1.clone();

        // Modify cloned object
        enemy2.setWeapon("Laser Gun");

        System.out.println("Original Enemy");
        enemy1.showDetails();

        System.out.println();

        System.out.println("Cloned Enemy");
        enemy2.showDetails();
    }
    
}
