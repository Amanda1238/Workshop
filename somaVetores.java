public class somaVetores {
    public static void main(String[] args) {
        int[] vetor = {10, 20, 30, 40, 50};
        int soma = 0;
        
        for (int i = 0; i < vetor.length; i++) {
            soma += vetor[i]; 
        }
        //Guilherme Epifânio esteve aqui
        System.out.println("A soma dos elementos és: " + soma);
    }
}