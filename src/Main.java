public class Main {
    public static void main(String[] args) {
        System.out.println("--- Simulando sua Partida ---");
        Jogador heroi = new Jogador("Goku");

        System.out.println("\nDerrotando um Inimigo...");
        heroi.adicionarPontos(50);

        System.out.println("\nRecebendo um ataque forte...");
        heroi.receberDano(40);

        System.out.println("\nUsando uma poção...");
        heroi.receberCura(25);

        System.out.println("\nusando uma poção forte...");
        heroi.receberCura(30);

        System.out.println("\nrecebendo um ataque Devastador");
        heroi.receberDano(150);
    }
}