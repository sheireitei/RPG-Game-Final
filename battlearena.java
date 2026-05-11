import java.util.Scanner;

public class battlearena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        enemy[] monsterWave = new enemy[4];
        monsterWave[0] = new slime();
        monsterWave[1] = new dragon();
        monsterWave[2] = new slime();
        monsterWave[3] = new undead();

        System.out.println("=============================================");
        System.out.println("           ARENA RPG: MONSTER WAVE ");
        System.out.println("=============================================");
        System.out.println(" WATCH OUT! A group of monsters ambushes you! ");

        boolean isPlaying = true;

        while (isPlaying) {
            System.out.println("\n--- MONSTER'S STATUS ---");
            for (int i = 0; i < monsterWave.length; i++) {
                if (monsterWave[i].healthPoint > 0) {
                    System.out.println((i + 1) + ". " + monsterWave[i].enemyName + " (HP: " + monsterWave[i].healthPoint +")");
                } else {
                    System.out.println((i + 1) + ". " + monsterWave[i].enemyName + " [DIED]");
                }
            }
         
            System.out.println("5. Escaped from the battle");
            System.out.println("\nChoose a target to attack (1/2/3/4) or 5 to escape");
            int pilihanTarget = input.nextInt();

            if (pilihanTarget == 5) {
                System.out.println("\nYou escaped from the battle");
                isPlaying = false;
                continue;
            }

            if (pilihanTarget < 1 || pilihanTarget > 4) {
                System.out.println("Invalid choice! You lose your turn.");
            } else {
                System.out.println("Enter your attack power (1-100): ");
                int power = input.nextInt();

                System.out.println("\n>>> YOUR ATTACK RESULT <<<");
                int indexMonster = pilihanTarget - 1;
                monsterWave[indexMonster].takeDamage(power);

                if (monsterWave[indexMonster].healthPoint <= 0) {
                    System.out.println("You killed this monster.");

                    if (monsterWave[indexMonster] instanceof canloot) {
                        canloot monsterLoot = (canloot) monsterWave[indexMonster];
                        monsterLoot.dropItem();
                    }
                } 
            }

           System.out.println("\n MONSTER'S TURN");

            for (int i = 0; i < monsterWave.length; i++) {
                 enemy activeMonster = monsterWave[i];

                  if (activeMonster.healthPoint <= 0) {
                        System.out.println(activeMonster.enemyName
                        + " has been slain. It cannot attack.");
                continue;
            }

                 activeMonster.suaraKhas();

        if (activeMonster instanceof canfly) {

        System.out.println("[WARNING! AIR ATTACK DETECTED]");

        canfly flyingMonster = (canfly) activeMonster;
        flyingMonster.takeOff();
        flyingMonster.airAttack();

    } else {

        activeMonster.attackPlayer();
    }
}
          
            System.out.println("-----------------------------------------------------");
        }
        boolean allDied = true;
        for (int i = 0; i < monsterWave.length; i ++) {
            if (monsterWave[i].healthPoint > 0) {
                allDied = false;
                break;
            }
        }

        if (allDied) {
            System.out.println("\nCONGRATULATIONS! You've defeated this monster wave.");
            isPlaying = false;
        }
        input.close();
        System.out.println("The game has ended.");
    }
}
