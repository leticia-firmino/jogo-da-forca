import java.util.Random;
import java.util.Scanner;

public class JogoDaForca{
    private final String[] dicionario;
    private final int errosMax = 6;

    private String palavraSecreta; 
    private char[] letras; //letras = palavraSecreta.toCharArray()
    public char[] letrasReveladas;

    private char[] letrasUsadas;
    private int contUsadas;

    private boolean[] revelada;
    private int errosAtuais;
    private int rodadas; 
    public String imprimirErros;

    
    //construtor
    public JogoDaForca(String[] dicionario){
        this.dicionario = dicionario;
        this.errosAtuais = 0;
        this.contUsadas = 0;
        this.letrasUsadas = new char[26];
    }

    public void sortearPalavra() {
        Random r = new Random();
        int i = r.nextInt(dicionario.length);
        palavraSecreta = dicionario[i];
        letras = palavraSecreta.toCharArray();
        letrasReveladas = new char[palavraSecreta.length()];
        for (int j=0; j<letrasReveladas.length; j++){
            letrasReveladas[j] = '_';
        }

    }

    public boolean jogada(char letra){
        if (letraJaUsada(letra)) {
            System.out.println("Você já usou essa letra!");
            return false; 
        }
        registrarLetraUsada(letra);

        boolean acertou = false;
        for (int i=0; i<letras.length; i++){
            if (letras[i] == letra){
                letrasReveladas[i] = letra;
                acertou = true;
            }
        }
        if (!acertou) {
            errosAtuais++;
        }
        return acertou; 
    }

    //metodo para verificar repetição
    private boolean letraJaUsada(char letra) {
        for (int i = 0; i < contUsadas; i++) {
            if (letrasUsadas[i] == letra) {
                return true;
            }
        }
        return false;
    }

    //método para registrar letra usada
    private void registrarLetraUsada(char letra) {
        letrasUsadas[contUsadas] = letra;
        contUsadas++;
    }

    public boolean venceu(){
        for (char c : letrasReveladas) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean perdeu(){
        return errosAtuais >= errosMax;
    }

    public void mostrarStatus() {
        System.out.print("Palavra: ");
        for (char c : letrasReveladas) {
            System.out.print(c + " ");
        }
        System.out.println();

        System.out.print("Usadas: ");
        if (contUsadas == 0) {
            System.out.println("—");
        } else {
            for (int i = 0; i < contUsadas; i++) {
                System.out.print(letrasUsadas[i] + " ");
            }
        System.out.println();
        }
    }

    public void imprimirErros(){
        System.out.println("(erros:" + errosAtuais + "/" + errosMax + ")");
    }

}