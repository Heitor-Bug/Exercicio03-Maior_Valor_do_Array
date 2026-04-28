// Nome: Heitor Afonso Vieira de Almeida
// Matrícula: 1261947346


public class App {
    public static void main(String[] args) throws Exception {
        int[] Array = {100,50,75};
        
        System.out.println("Maior Valor: "+encontrarMaior(Array));
    }

    public static int encontrarMaior(int Array[]){
        int maior = Array[0];
        for (int i = 0; i < Array.length; i++) {
            if (Array[i]>=maior) {
                maior = Array[i];
            }
        }
        return maior;
    }
    
}
