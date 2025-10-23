public class Main {
        public static void main(String[] args) {
            System.out.println("=== ИНФОРМАЦИЯ О БОССЕ ===");
            Boss boss = new Boss();
            boss.setHealth(1000);
            boss.setDamage(50);

            boss.setDefenseType("Магическая защита");

            System.out.println("Здоровье босса: " + boss.getHealth());
            System.out.println("Урон босса: " + boss.getDamage());
            System.out.println("Тип защиты босса: " + boss.getDefenseType());

            System.out.println("\n=== ИНФОРМАЦИЯ О ГЕРОЯХ ===");
            Hero[] heroes = createHeroes();

            for (int i = 0; i < heroes.length; i++) {
                System.out.println("--- Герой " + (i + 1) + " ---");
                System.out.println("Здоровье: " + heroes[i].getHealth());
                System.out.println("Урон: " + heroes[i].getDamage());

                String superpower = heroes[i].getSuperpower();
                if (superpower != null) {
                    System.out.println("Суперспособность: " + superpower);
                } else {
                    System.out.println("Суперспособность: отсутствует");
                }
                System.out.println();
            }
        }

        public static Hero[] createHeroes() {
            Hero hero1 = new Hero(100, 20, "Невидимость");
            Hero hero2 = new Hero(80, 25);
            Hero hero3 = new Hero(120, 15, "Летание");
            Hero[] heroesArray = {hero1, hero2, hero3};
            return heroesArray;
        }
    }

