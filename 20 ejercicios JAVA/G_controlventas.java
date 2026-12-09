import java.util.Scanner;

public class G_controlventas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Double ventas, promedio, total_ventas = 0.0;
        int cant_grupos, suma_grupo, num_grupo, vendedores, rechazados, total_validos = 0;
        Double max_ventas, min_ventas, mejor_promedio, mejor_grupo = 0.0;
        int cont_baja, cont_media, cont_alta = 0;
        String respuesta = "";
        do {
            total_ventas = 0.0;
            total_validos = 0;
            rechazados = 0;

            cont_baja = 0;
            cont_media = 0;
            cont_alta = 0;

            max_ventas = 0.0;
            min_ventas = 101.0;
            mejor_promedio = 0.0;
            mejor_grupo = 0.0;

            System.out.println(" === Control de ventas comerciales === ");
            System.out.print("Ingrese la cantidad de grupos que desea evaluar:  ");
            cant_grupos = sc.nextInt();
            while (cant_grupos < 1 || cant_grupos > 10) {
                System.out.println("Solo se puede hasta 10 grupos");
                System.out.print("Ingrese nuevamente...");
                cant_grupos = sc.nextInt();
            }
            for (int i = 1; i <= cant_grupos; i++) {
                System.out.println("Procesando grupo " + i);
                suma_grupo = 0;
                promedio = 0.0;
                for(vendedores = 1; vendedores <= 8; vendedores++) {
                    System.out.print("Vendedor " + vendedores + " ingrese las ventas:  ");
                    ventas = sc.nextDouble();
                    while (ventas < 100 || ventas > 5000) {
                        System.out.println("Las ventas deben estar entre 100 y 5000");
                        System.out.print("Ingrese nuevamente las ventas del vendedor " + vendedores + ": ");
                        ventas = sc.nextDouble();
                    }
                    if (ventas >= 100 && ventas <= 1499) {
                        System.out.println("CATEGORIA: VENTAS BAJAS");
                        cont_baja = cont_baja + 1;
                    } else if (ventas >= 1500 && ventas <= 3499) {
                        System.out.println("CATEGORIA: VENTAS MEDIAS");
                        cont_media = cont_media + 1;
                    } else if (ventas >= 3500 && ventas <= 5000) {
                        System.out.println("CATEGORIA: VENTAS ALTAS");
                        cont_alta = cont_alta + 1;
                    } 
                    if(ventas>max_ventas){
                        max_ventas = ventas;
                    }
                    if(ventas<min_ventas){
                        min_ventas = ventas;
                    }
                    suma_grupo = (int) (suma_grupo + ventas);
                    total_ventas = total_ventas + ventas;
                    total_validos = total_validos + 1;

                }
                promedio = (double) (suma_grupo / 8);
                if(promedio>mejor_promedio){
                    mejor_promedio = promedio;
                    mejor_grupo = (double) i;
                }
                System.out.println("   INFORME PARCIAL DEL GRUPO   ");
                System.out.println("Suma de ventas del grupo: " + suma_grupo);
                System.out.println("Promedio del grupo: " + promedio);

            }
            if (total_validos > 0){System.out.println("       INFORME GENERAL     ");
            System.out.println("Cantidad de vendedores evaluados: " + total_validos);
            System.out.println("Registros rechazados: " + rechazados);
            System.out.println("Suma de todas las ventas: " + total_ventas);
            System.out.println(" Promedio general: "+ (total_ventas / total_validos));
            System.out.println("Venta más alta: " + max_ventas);
            System.out.println("Venta más baja: " + min_ventas);
            System.out.println("Grupo con mejor promedio: " + mejor_grupo + " con un promedio de: " + mejor_promedio);
            System.out.println("     Clasificacion y porcentajes    ");
            System.out.println("Ventas Bajas: " + cont_baja + " (" + (cont_baja * 100.0 / total_validos) + "%)");
            System.out.println("Ventas Medias: " + cont_media + " (" + (cont_media * 100.0 / total_validos) + "%)");
            System.out.println("Ventas Altas: " + cont_alta + " (" + (cont_alta * 100.0 / total_validos) + "%)");
        }else{
            System.out.println("No se procesaron vendedores válidos.");
        }
            System.out.print("Desea evaluar otro conjunto de grupos? (si/no): ");
            respuesta = sc.next();
        } while (respuesta.equalsIgnoreCase("si"));
    }
}
