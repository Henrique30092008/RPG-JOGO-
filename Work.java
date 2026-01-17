public class Work {

    public String nome;
    public int health;
    public int damage;

    public void ataque(Work oponente) {

        System.out.println("O seu " +  nome + " tem " + health + " de vida e " + damage + " dano");
        oponente.health = oponente.health - this.damage;
        System.out.println("A vida do " + oponente.nome + " agora é: " + oponente.health);
        
    }

}