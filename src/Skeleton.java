    public class Skeleton extends Boss{
private int arrowCount;

        public Skeleton(String name, int health, int damage, Weapon weapon, int i) {
            super(name, health, damage, weapon);
    }

    public int getArrowCount() {
        return arrowCount;
    }

    public void setArrowCount(int arrowCount) {
        this.arrowCount = arrowCount;
    }

    @Override
    public void printInfo() {
        System.out.println("Skeleton Info:");
        System.out.println("Name: " + getName());
        System.out.println("Health: " + getHealth());
        System.out.println("Damage: " + getDamage());
        System.out.println("Weapon: " + getWeapon().getName() + " (" + getWeapon().getType() + ")");
        System.out.println("Arrow Count: " + arrowCount);
    }
}
