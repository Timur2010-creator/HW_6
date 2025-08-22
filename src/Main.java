public class Main {
        //Hi sensei
    public static void main(String[] args) throws InterruptedException {
            Weapon bossWeapon = new Weapon(WeaponType.GUN, "Inferno Blaster");
            Boss boss = new Boss("Doom King", 500, 80, bossWeapon);
            boss.printInfo();

            System.out.println();

            Weapon skeletonWeapon1 = new Weapon(WeaponType.STONE, "Bone Pebble");
            Skeleton skeleton1 = new Skeleton("Skeleton Archer", 150, 30, skeletonWeapon1, 25);
            skeleton1.printInfo();

            System.out.println();

            Weapon skeletonWeapon2 = new Weapon(WeaponType.SWORD, "Rusty Blade");
            Skeleton skeleton2 = new Skeleton("Skeleton Warrior", 180, 40, skeletonWeapon2, 0);
            skeleton2.printInfo();

            System.out.println("End of program");
    }
}