public class undead extends enemy implements canloot {
    public undead() {
       super(" Nemesis",150);
    }

    @Override
    public void attackPlayer() {
    System.out.println(this.enemyName + " is chasing you. Player HP -20");
    }

    @Override
    public void suaraKhas() {
        System.out.println(this.enemyName + ": AAAAAAAAKHHHH... Let me eat your BRAIN!");
    }

    @Override
    public void dropItem() {
        System.out.println("Loot Drop: " + this.enemyName + " drop 1 brain! (Rare)");
    }
}