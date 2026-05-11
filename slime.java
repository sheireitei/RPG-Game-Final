public class slime extends enemy implements canloot {
    public slime() {
        super(" Rimuru", 50);
    }

    @Override
    public void attackPlayer() {
        System.out.println(this.enemyName + " jump and spray acid! Player HP -15");
    }

    @Override
    public void suaraKhas() {
        System.out.println(this.enemyName + ": Blubbb, I'll trap you!");
    }

    @Override
    public void dropItem() {
        System.out.println("Loot Drop:" + this.enemyName + " drop healing potion 1x! (Common)");
    }

}
