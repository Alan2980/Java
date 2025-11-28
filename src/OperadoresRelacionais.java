public class OperadoresRelacionais {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        // igualdade 
        boolean igual = (a == b);
        System.out.println("Igualdade: " + igual);

        // diferença
        boolean diferença =(a != b);
        System.out.println("Igualdade:" + diferença);

        // maior que
        boolean maior = (a > b);
        System.out.println("Maior que:" + maior);

         // menor que
        boolean menor = (a > b);
        System.out.println("Menor que:" + menor);

        // maior ou igual
        boolean maiorOuIgual = (a >= b);
        System.out.println("Maior ou Igual:" + maiorOuIgual);

        // menor ou igual
        boolean menorOuIgual = (a <= b);
        System.out.println("Menor ou Igual:" + menorOuIgual);
    }
}
