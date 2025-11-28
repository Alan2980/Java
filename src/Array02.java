public class Array02 {
    public static void main(String[] args) {
        // array bidimensiona
        int[] [] matriz = {
            {1,2,3},// matriz 3x3
            {4,5,6},
            {7,8,9}
        };

        // Acessando os elementos da matriz
        System.out.println("Elemento da posição: linha [0], coluna [0] = " + matriz[0][0]);
        System.out.println("Elemento da posição: linha [0], coluno [2] = " + matriz[0][2]);
        
        // Lendo todos os elementos da matriz
        System.out.println("Lendo todos os elementos da matriz com for");

        for(int 1 = 0; 1 < matriz.length; 1 ++);{ //Percorrendo 

        for(int c = 0; c < matriz.length; c++ ) {//Percorrendo as colunas
            System.out.println("Elemento da posição: linha["+ c +"] = " + matriz[1][c]);

        }
    }
    }
    

