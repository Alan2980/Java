public class Array01 {
    public static void main  (String[] args) {
        
        // declaração de um array de inteiros 
        int[] numeros = {1,2,3,4,5};

        // acessando os elementos do array
        System.out.println("Elementos do array:" + numeros[0]);
        System.out.println("Elementos do array:" + numeros[3]);
        System.out.println("Elementos do array:" + numeros[2]); 
        System.out.println("Elementos do array:" + numeros[4]);
       for (int iten: numeros) {
        System.out.println("numero: " + iten);
       }

    }
}