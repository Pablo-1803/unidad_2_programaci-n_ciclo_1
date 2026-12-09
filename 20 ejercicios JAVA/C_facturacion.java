import java.util.Scanner;
public class C_facturacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double importe, impuesto, total_factura = 0.0;
        double suma_grupo, total_general, total_impuestos = 0.0;
        double max_importe, min_importe = 0.0;

        int cant_grupos, num_grupo, registro = 0;
        int total_validos, rechazados = 0;
        int cont_pequenas, cont_medianas, cont_grandes = 0;

        String respuesta = ("");

        do{
            total_general = 0;
            total_impuestos = 0;
            total_validos = 0;
            rechazados = 0;

            cont_pequenas = 0;
            cont_medianas = 0;
            cont_grandes = 0;

            max_importe = 0;
            min_importe = 10001;

            System.out.println(" === SISTEMA DE FACTURACION ==");
            System.out.println("Cuantos grupos de factura desea procesar?");
            cant_grupos = sc.nextInt();
            for(num_grupo = 1; num_grupo <= cant_grupos; num_grupo++){
                System.out.println("Procesando grupo " + num_grupo + "...");
                suma_grupo = 0;
                for(registro = 1; registro <= 5; registro++){
                    System.out.println("Factura " + registro + " ingrese el importe en dolares 1$ - 10000$");
                    importe = sc.nextInt();
                    
                    while( importe < 1 || importe > 10000){
                        rechazados = rechazados + 1;
                        System.out.println("Error: importe fuera del rango.");
                        System.out.println("Ingrese nuevamente");
                        importe = sc.nextInt();
                    }
                    if (importe >= 1 && importe <= 1000) {
                        System.out.println("Factura pequena");
                        cont_pequenas = cont_pequenas + 1;
                    }
                    if (importe >= 1001 && importe <= 5000) {
                        System.out.println("Factura mediana");
                        cont_medianas = cont_medianas + 1;
                    }
                    if ( importe >=5001 && importe <= 10000) {
                        System.out.println("Factura grande");
                        cont_grandes = cont_grandes +1;
                    }
                    if (importe > max_importe) {
                        max_importe = importe;
                    }
                    if (importe < min_importe) {
                        min_importe = importe;
                    }
                    impuesto = importe * 0.15;
                    total_factura = impuesto + importe;
                    System.out.println("Immpuesto del 15%: " + impuesto + " | Total a pagar = " + total_factura);
                    suma_grupo = suma_grupo + importe;
                    total_general = total_general + importe;
                    total_impuestos = total_impuestos + impuesto;
                    total_validos = total_validos + 1;
                }
                System.out.println("=========================");
                System.out.println("INFORME PARCIAL - GRUPO" + num_grupo);
                System.out.println("Subtotal facturado del grupo $" + suma_grupo);
                System.out.println("Promedio del grupo $" + suma_grupo/5);
            }
            System.out.println("===============================");
            System.out.println(" INFORME GENERAL DE FACTURACION ");
            System.out.println("===============================");
            if(total_validos > 0 ){
                System.out.println("Total de facturas validas: "+total_validos);
                System.out.println("Registros rechazados o errores: "+rechazados);
                System.out.println("Total general sin impuestos: $"+total_general);
                System.out.println("Total recaudado en impuestos: $"+total_impuestos);
                System.out.println("Gran total importe + IVA: $"+(total_general + total_impuestos));
                System.out.println("Promedio general por factura: $"+total_general/total_validos);
                System.out.println("Factura mas alta: $"+max_importe);
                System.out.println("Fcatura mas baja: $"+min_importe);
                System.out.println(" ==== Clasificaion y porcentajes ====");
                System.out.println("Pequenas: "+cont_pequenas+"("+(cont_pequenas*100)/total_validos+"%)");
                System.out.println("Medianas: "+cont_medianas+"("+(cont_medianas*100)/total_validos+"%)");
                System.out.println("Grandes: "+cont_grandes+"("+(cont_grandes*100)/total_validos+"%)");
            }else{
                System.out.println("No se procesaron facturas válidas en esta jornada");
            }
            System.out.println("Desea hacer otro registro? si/no");
            respuesta = sc.next();
        }while(respuesta.equals("si"));

    }
}
