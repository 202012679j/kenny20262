public class Leenumeros {
    
    public static void main(String[] args) {
        int primernumero, segundonumero;
        
        System.out.println("ingresa el primer numero: ");
        primernumero = Integer.parseInt(System.console().readLine());

        System.out.println("ingresa el segundo numero: ");
        segundonumero = Integer.parseInt(System.console().readLine());

        int total;
        total = primernumero + segundonumero;

        System.out.println("El resultado es: "+ total);

    }
}
