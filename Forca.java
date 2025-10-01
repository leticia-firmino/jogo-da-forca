import java.util.Scanner;

public class Forca{
    public static void main (String[] args) {

        String[] dicionario ={"JAVA", "IRMA", "FILHA", "CHATA", "FAMILIA","ARRAY", "COMPUTADOR", "PROGRAMAR", "RELOGIO", "CELULAR", "AULA", "FACULDADE", "ESCOLA", "PROVA", "LABORATORIO", "PROFESSOR", "FISCAL", "LINDA"};
        JogoDaForca jogo = new JogoDaForca(dicionario);
        jogo.sortearPalavra();



        Scanner sc = new Scanner(System.in);
        System.out.println("=== FORCA ===");
        while (true){
            jogo.mostrarStatus();

            System.out.print("Digite uma letra: ");

            String entrada = sc.next();       // lê como String
            char letra = entrada.charAt(0);   // pega o primeiro caractere

            System.out.println("Palpite: " + letra);
            
            boolean acertou = jogo.jogada(letra);

            jogo.imprimirErros();
            
            if (acertou) {
                System.out.println("Acertou!");
                System.out.println(" ");
            } else {
                System.out.println("Errou!");
                System.out.println(" ");
            }

            if (jogo.venceu()) {
                System.out.println(" ");
                System.out.println("Você VENCEU!");
                jogo.mostrarStatus();
                break;
            }

            if (jogo.perdeu()) {
                System.out.println(" ");
                System.out.println("Você PERDEU!");
                jogo.mostrarStatus();
                break;
            }

            
            //System.out.println("Palavra: " + new String(jogo.letrasReveladas));
            //System.out.println("Usadas: " + letrasUsadas);
            //System.out.println("(erros:" + errosAtuais + "/" + errosMax);
 
            //System.out.println(acertou);
            //System.out.println(jogo.letrasReveladas);
        }

        sc.close();

    }
}