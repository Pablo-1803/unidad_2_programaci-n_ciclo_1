import java.util.Scanner;
public class Cafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int clientes, productos, i, tipo_prod, cant_prod, total, recaudado = 0;
        String nombre, nombre_prod = "";
        Double cafe, sandwich, jugo_natural = 0.0;
        Double tipo = 0.0;
        cafe = 1.50;
        sandwich = 2.50;
        jugo_natural = 2.00;
        
        System.out.println("  SISTEMA PARA CAFETERIA  ");
        System.out.println("Cuantos clientes desea procesar?");
        clientes = sc.nextInt();
        while(clientes < 1 ) {
            System.out.println("Error, datos invalidos");
            System.out.println("Ingrese nuevamente");
            clientes = sc.nextInt();
        }
        for( i = 1; i <= clientes; i++) {
            System.out.println("Cliente "+i+" Ingrese su nombre");
            nombre = sc.next();
            System.out.println("Ingrese el  Nro del producto que comprara: 1 = Café, 2 = Sándwich, 3 = Jugo natural");
            tipo_prod = sc.nextInt();
            while(tipo_prod < 1 || tipo_prod > 3) {
                System.out.println("Error, datos invalidos ingrese nuevamente");
                tipo_prod = sc.nextInt();
            }
            switch (tipo_prod){
                case 1:
                    tipo = cafe;
                    nombre_prod = "CAFE";
                    System.out.println("Producto seleccionado: cafe $"+tipo);
                    break;
                case 2:
                    tipo = sandwich;
                    nombre_prod = "SANDWICH";
                    System.out.println("Producto seleccionado: sandwich $"+tipo);
                    break;
                case 3:
                    tipo = jugo_natural;
                    nombre_prod = "JUGO NATURAL";
                    System.out.println("Producto seleccionado: Jugo natural $"+tipo);
                    break;
            }
            System.out.println("Cuantos productos desea comprar?");
            cant_prod = sc.nextInt();
            total = (int) (cant_prod * tipo);
            System.out.println("El cliente "+nombre+" ha comprado: "+cant_prod+" "+nombre_prod);
            System.out.println("Su total es de: $"+ total);
            recaudado = recaudado+total;
        }
        System.out.println("El total recaudado es de: $"+recaudado);

    }
}
