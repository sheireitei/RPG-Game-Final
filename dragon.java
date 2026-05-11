public class dragon extends enemy implements canfly, canloot {
    public dragon() {
        super(" Yu Zhong", 500);
    }
    
    @Override
    public void attackPlayer() {
    System.out.println(this.enemyName + " is slashing you. Player HP -50");
    }

    @Override
    public void suaraKhas() {
        System.out.println(this.enemyName + ": I will be the truth this world desperately needs.");
    }

    @Override
    public void takeOff() {
        System.out.println(this.enemyName + " soar high! Hard to attack.");
    }

    @Override
    public void airAttack() {
        System.out.println(this.enemyName + " unleash a firestorm! Player HP -80");
    }

    @Override
    public void dropItem() {
        System.out.println("Loot Drop: " + this.enemyName + " drop armor scales! (Legendary)");
    }
}
