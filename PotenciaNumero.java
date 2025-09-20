public class PotenciaNumero{
    public static void main(String[] args) {
        int a = 2;
        int b = 6;

        System.out.println("\nLa potencia es: ");
        System.out.print (a + "^" + b + " = ");
   
        int resultado = potencia(a, b);
        System.out.println(" = " + resultado);
    }

    public static int potencia(int a, int b) {
        
        if (b == 0) {
            return 1;
        } else {
            System.out.print(a);
            if (b > 1) {
                System.out.print(" * ");
            }
            return a * potencia(a, b - 1);
        }
    }
}
